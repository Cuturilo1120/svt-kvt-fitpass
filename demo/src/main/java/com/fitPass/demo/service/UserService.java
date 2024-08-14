package com.fitPass.demo.service;

import com.fitPass.demo.model.entity.User;

public interface UserService {
    String authenticate(String email, String password);
}
