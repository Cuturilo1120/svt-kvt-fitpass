package com.fitPass.demo.model.dto;

import com.fitPass.demo.model.entity.User;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class UserDTO {

    private Long id;

    @NotBlank
    private String email;


    public UserDTO(User createdUser) {
        this.id = createdUser.getId();
        this.email = createdUser.getEmail();
    }
}
