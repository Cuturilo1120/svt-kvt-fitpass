package com.fitPass.demo.service;

import com.fitPass.demo.model.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserService {
    String authenticate(String email, String password);
    Optional<User> findUserByEmail(String email);
    UserDetails loadUserByUsername(String email);
}
