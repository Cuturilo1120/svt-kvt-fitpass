package com.fitPass.demo.service;

import com.fitPass.demo.model.dto.UserDTO;
import com.fitPass.demo.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User findByEmail(String email);

    User createUser(UserDTO userDTO);

    List<User> findAll();

    User updateUser(UserDTO userDTO, String email);

    boolean changePassword(String email, String oldPassword, String newPassword);

    Optional<User> findById(Long id);

}
