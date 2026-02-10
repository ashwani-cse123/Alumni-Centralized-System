package com.alumni.Alumni.responseDto;

import java.time.LocalDateTime;

import com.alumni.Alumni.enums.Role;
import com.alumni.Alumni.enums.UserStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private UserStatus userStatus;
    private LocalDateTime createdAt;
    private Integer followers;

}
