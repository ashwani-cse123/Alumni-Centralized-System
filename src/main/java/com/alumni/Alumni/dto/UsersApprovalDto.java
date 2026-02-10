package com.alumni.Alumni.dto;

import com.alumni.Alumni.enums.UserStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersApprovalDto {

    private Long userId;
    private UserStatus status; 

}
