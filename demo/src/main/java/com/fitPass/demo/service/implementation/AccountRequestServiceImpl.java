package com.fitPass.demo.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.entity.AccountRequest;
import com.fitPass.demo.model.entity.RequestStatus;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.repository.AccountRequestRepository;
import com.fitPass.demo.service.AccountRequestService;
import com.fitPass.demo.service.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AccountRequestServiceImpl implements AccountRequestService {

    @Autowired
    private AccountRequestRepository accountRequestRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public AccountRequest findById(Long id) {
        Optional<AccountRequest> accountRequest = accountRequestRepository.findById(id);
        if (!accountRequest.isEmpty()) {
            return accountRequest.orElse(null);
        }
        return null;
    }

    @Override
    public List<AccountRequest> findAllPending() {
        return this.accountRequestRepository.findAllPending();
    }

    @Override
    public AccountRequest createAccountRequest(AccountRequest accountRequest) {
        // Check if email already exists in User entity
        User existingUser = userService.findByEmail(accountRequest.getEmail());
        if (existingUser != null) {
            return null; // or handle duplicate email scenario
        }

        Optional<AccountRequest> existingPendingRequest = accountRequestRepository.findByEmailAndStatus(accountRequest.getEmail(), RequestStatus.PENDING);
        if (existingPendingRequest.isPresent()) {
            return null; // or handle duplicate pending request scenario
        }

        // Set default values
        accountRequest.setEmail(accountRequest.getEmail());
        accountRequest.setPassword(passwordEncoder.encode(accountRequest.getPassword()));
        accountRequest.setAddress(accountRequest.getAddress());
        accountRequest.setCreatedAt(LocalDate.now()); // Set current date
        accountRequest.setStatus(RequestStatus.PENDING); // Set status to PENDING

        // Save entity using repository
        return accountRequestRepository.save(accountRequest);
    }

    @Override
    public void acceptRequest(Long id) {
        AccountRequest request = accountRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account request not found with id: " + id));

        // Perform logic to accept the request (update status, etc.)
        request.setStatus(RequestStatus.ACCEPTED);

        // Save the updated request
        accountRequestRepository.save(request);
    }

    @Override
    public void rejectRequest(Long id) {
        AccountRequest request = accountRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account request not found with id: " + id));

        // Perform logic to reject the request (update status, etc.)
        request.setStatus(RequestStatus.REJECTED);

        // Save the updated request
        accountRequestRepository.save(request);
    }

}
