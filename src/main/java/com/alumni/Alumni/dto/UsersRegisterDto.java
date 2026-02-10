package com.alumni.Alumni.dto;

import com.alumni.Alumni.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersRegisterDto {

    private String name;

    private String email;

    private String password;

    private Role role;   // STUDENT / ALUMNI

}
