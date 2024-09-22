package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PasswordChangeDTO {

    private String oldPassword;

    private String newPassword;

}
