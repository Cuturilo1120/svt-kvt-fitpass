package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.JwtAuthenticationRequest;
import com.fitPass.demo.model.dto.PasswordChangeDTO;
import com.fitPass.demo.model.dto.UserDTO;
import com.fitPass.demo.model.dto.UserTokenState;
import com.fitPass.demo.model.entity.Administrator;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.security.TokenUtils;
import com.fitPass.demo.service.implementation.UserServiceImpl;
import com.fitPass.demo.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {

    UserService userService;
    UserDetailsService userDetailsService;
    AuthenticationManager authenticationManager;
    TokenUtils tokenUtils;

    @Autowired
    public UserController(UserServiceImpl userService, AuthenticationManager authenticationManager,
                          UserDetailsService userDetailsService, TokenUtils tokenUtils){
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.tokenUtils = tokenUtils;
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDTO>> loadAll() {
        List<User> users = this.userService.findAll();
        if(users == null){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
        List<UserDTO> userDtos = new ArrayList<>();
        for(User user:users){
            if(!(user instanceof Administrator)){
                UserDTO userDTO = new UserDTO(user);
                userDtos.add(userDTO);
            }
        }
        return new ResponseEntity<>(userDtos,HttpStatus.OK);
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> create(@RequestBody @Validated UserDTO newUser){

        User createdUser = userService.createUser(newUser);

        if(createdUser == null){
            return new ResponseEntity<>(null, HttpStatus.NOT_ACCEPTABLE);
        }
        UserDTO userDTO = new UserDTO(createdUser);

        return new ResponseEntity<>(userDTO, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserTokenState> createAuthenticationToken(
            @RequestBody JwtAuthenticationRequest authenticationRequest, HttpServletResponse response) {

        // Ukoliko kredencijali nisu ispravni, logovanje nece biti uspesno, desice se
        // AuthenticationException
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                authenticationRequest.getEmail(), authenticationRequest.getPassword()));

        // Ukoliko je autentifikacija uspesna, ubaci korisnika u trenutni security
        // kontekst
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Kreiraj token za tog korisnika
        UserDetails user = (UserDetails) authentication.getPrincipal();
        String jwt = tokenUtils.generateToken(user);
        int expiresIn = tokenUtils.getExpiredIn();

        // Vrati token kao odgovor na uspesnu autentifikaciju
        return ResponseEntity.ok(new UserTokenState(jwt, expiresIn));
    }


    @GetMapping("/profile")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public User user(Principal user) {
        return this.userService.findByEmail(user.getName());
    }

    @PutMapping("/profile/edit")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<UserDTO> updateProfile(@RequestBody @Validated UserDTO userDTO, Principal user) {
        User updatedUser = userService.updateUser(userDTO, user.getName());
        if (updatedUser == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        UserDTO updatedUserDTO = new UserDTO(updatedUser);
        return new ResponseEntity<>(updatedUserDTO, HttpStatus.OK);
    }

    @PutMapping("/change-password")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> changePassword(@RequestBody PasswordChangeDTO passwordChangeRequest, Principal principal) {
        String email = principal.getName();
        boolean result = userService.changePassword(email, passwordChangeRequest.getOldPassword(), passwordChangeRequest.getNewPassword());

        if (result) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Old password is incorrect or user does not exist");
        }
    }

}


