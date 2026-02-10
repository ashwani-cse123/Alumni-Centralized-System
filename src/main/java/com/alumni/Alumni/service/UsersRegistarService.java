package com.alumni.Alumni.service;

import java.util.List;

import com.alumni.Alumni.dto.LoginDto;
import com.alumni.Alumni.dto.UsersApprovalDto;
import com.alumni.Alumni.dto.UsersRegisterDto;
import com.alumni.Alumni.responseDto.LoginResponse;
import com.alumni.Alumni.responseDto.UsersregistarResponse;

public interface UsersRegistarService {

    UsersregistarResponse registarUsers(UsersRegisterDto usersRegisterDto) throws Exception;

    LoginResponse loginUser(LoginDto loginDto) throws Exception;
    List<LoginResponse> getAllUsers();
    String adminApproved(UsersApprovalDto usersApprovalDto);
    

}
