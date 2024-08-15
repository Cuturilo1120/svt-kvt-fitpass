package com.fitPass.demo.service.Impl;

import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.repository.UserRepository;
import com.fitPass.demo.service.UserService;
import com.fitPass.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserSerivceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public String authenticate(String email, String password){
        Optional<User> userOptional = userRepository.findUserByEmail(email);

        if (userOptional.isPresent()){
            User user = userOptional.get();
            if (user.getPassword().equals(password)){
                return jwtUtil.generateToken(email);
            }
        }
        return null;
    }

    @Override
    public Optional<User> findUserByEmail(String email){ return userRepository.findUserByEmail(email); }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<User> userOptional = findUserByEmail(email);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // Convert your User entity to a UserDetails object here
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail())
                    .password(user.getPassword())
                    .authorities("USER") // You can add roles/authorities here
                    .accountExpired(false)
                    .accountLocked(false)
                    .credentialsExpired(false)
                    .disabled(false)
                    .build();
        } else {
            throw new UsernameNotFoundException("User not found with email: " + email);
        }
    }


}
