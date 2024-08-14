package com.fitPass.demo.service.Impl;

import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.repository.UserRepository;
import com.fitPass.demo.service.UserService;
import com.fitPass.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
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

}
