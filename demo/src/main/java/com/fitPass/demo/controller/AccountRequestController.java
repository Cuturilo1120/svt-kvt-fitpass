package com.fitPass.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.fitPass.demo.model.dto.UserDTO;
import com.fitPass.demo.model.entity.AccountRequest;
import com.fitPass.demo.service.AccountRequestService;
import com.fitPass.demo.service.UserService;

import java.util.List;

@RestController
@RequestMapping("api/accountRequests")
public class AccountRequestController {

    @Autowired
    private AccountRequestService accountRequestService;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @PostMapping("/create")
    public ResponseEntity<AccountRequest> createAccountRequest(@RequestBody AccountRequest accountRequest) {
        AccountRequest createdRequest = accountRequestService.createAccountRequest(accountRequest);
        if (createdRequest != null) {
            return ResponseEntity.ok(createdRequest);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null); // or handle the error scenario
        }
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public List<AccountRequest> loadAll() {
        return this.accountRequestService.findAllPending();
    }

    @PostMapping("/{id}/accept")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> acceptRequest(@PathVariable Long id) {
        accountRequestService.acceptRequest(id);
        // Then, create a new user based on the accepted request
        AccountRequest accountRequest = accountRequestService.findById(id);
        if (accountRequest != null) {
            UserDTO newUserDTO = new UserDTO();
            newUserDTO.setEmail(accountRequest.getEmail());
            newUserDTO.setPassword(accountRequest.getPassword());
            newUserDTO.setAddress(accountRequest.getAddress());

            userService.createUser(newUserDTO);
        }

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> rejectRequest(@PathVariable Long id) {
        accountRequestService.rejectRequest(id);
        // Fetch the account request by ID
        AccountRequest accountRequest = accountRequestService.findById(id);
        return ResponseEntity.ok().build();
    }

}
