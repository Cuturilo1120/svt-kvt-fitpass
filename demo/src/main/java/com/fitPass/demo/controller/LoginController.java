package com.fitPass.demo.controller;

import com.fitPass.demo.model.dto.JwtAuthenticationRequest;
import com.fitPass.demo.model.dto.JwtResponse;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    UserService userService;

    @PostMapping(value = "/login")
    public ResponseEntity<?> login(@RequestBody JwtAuthenticationRequest authenticationRequest) {
        String token = userService.authenticate(authenticationRequest.getEmail(), authenticationRequest.getPassword());

        if (token != null) {
            return ResponseEntity.ok(new JwtResponse(token));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentication failed");
        }
    }

}
