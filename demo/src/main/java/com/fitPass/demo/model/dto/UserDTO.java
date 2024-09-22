package com.fitPass.demo.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.User;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class UserDTO {

    private Long id;

    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    private String address;


    private LocalDate birthday;

    private String city;

    private LocalDate createdAt;

    private String name;

    private String phoneNumber;

    private String surname;

    private String zipCode;

//    private Long imageId;

    public UserDTO(User createdUser) {
        this.id = createdUser.getId();
        this.email = createdUser.getEmail();
        this.password = createdUser.getPassword();
        this.address = createdUser.getAddress();
        this.birthday = createdUser.getBirthday();
        this.city = createdUser.getCity();
        this.createdAt = createdUser.getCreatedAt();
        this.name = createdUser.getName();
        this.phoneNumber = createdUser.getPhoneNumber();
        this.surname = createdUser.getSurname();
        this.zipCode = createdUser.getZipCode();
//        this.imageId = createdUser.getImage().getId();
    }

}
