package com.fitPass.demo.service.implementation;

import com.fitPass.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.fitPass.demo.model.dto.UserDTO;
import com.fitPass.demo.model.entity.User;
import com.fitPass.demo.service.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /*
    @Autowired
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Autowired
    public void setPasswordEncoder(PasswordEncoder passwordEncoder){
        this.passwordEncoder = passwordEncoder;
    }
*/
    @Override
    public User findByEmail(String email) {
        Optional<User> user = userRepository.findFirstByEmail(email);
        if (!user.isEmpty()) {
            return user.orElse(null);
        }
        return null;
    }

    @Override
    public User createUser(UserDTO userDTO) {

        Optional<User> user = userRepository.findFirstByEmail(userDTO.getEmail());

        if(user.isPresent()){
            return null;
        }

        User newUser = new User();
        newUser.setEmail(userDTO.getEmail());
        newUser.setPassword(userDTO.getPassword());
        newUser.setAddress(userDTO.getAddress());
        newUser.setCreatedAt(LocalDate.now());
        newUser = userRepository.save(newUser);

        return newUser;
    }

    @Override
    public List<User> findAll() {
        return this.userRepository.findAll();
    }


    @Override
    public User updateUser(UserDTO userDTO, String email) {
        Optional<User> existingUserOpt = userRepository.findFirstByEmail(email);
        if (!existingUserOpt.isPresent()) {
            return null;
        }

        User existingUser = existingUserOpt.get();
        existingUser.setAddress(userDTO.getAddress());
        existingUser.setBirthday(userDTO.getBirthday());
        existingUser.setCity(userDTO.getCity());
        existingUser.setName(userDTO.getName());
        existingUser.setPhoneNumber(userDTO.getPhoneNumber());
        existingUser.setSurname(userDTO.getSurname());
        existingUser.setZipCode(userDTO.getZipCode());

        return userRepository.save(existingUser);
    }

    @Override
    public boolean changePassword(String email, String oldPassword, String newPassword) {
        Optional<User> userOptional = userRepository.findFirstByEmail(email);
        if (userOptional.isEmpty()) {
            return false;
        }

        User user = userOptional.get();
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false;
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return true;
    }

    @Override
    public Optional<User>  findById(Long id) {
        return userRepository.findById(id);
    }


}
