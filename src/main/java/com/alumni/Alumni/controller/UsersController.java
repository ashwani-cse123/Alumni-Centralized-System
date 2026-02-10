package com.alumni.Alumni.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.alumni.Alumni.dto.LoginDto;
import com.alumni.Alumni.dto.UsersApprovalDto;
import com.alumni.Alumni.dto.UsersRegisterDto;
import com.alumni.Alumni.responseDto.LoginResponse;
import com.alumni.Alumni.responseDto.UsersregistarResponse;
import com.alumni.Alumni.service.UsersRegistarService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1")
public class UsersController {

    @Autowired
    private UsersRegistarService userRegistarService;

    @PostMapping("/registar")
    public ResponseEntity<?> creatUser(@RequestBody UsersRegisterDto registerDto) throws Exception {
        
        UsersregistarResponse responseDto = userRegistarService.registarUsers(registerDto);
        
        return ResponseEntity.ok(registerDto);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginDto loginDto) throws Exception {
        LoginResponse response = userRegistarService.loginUser(loginDto);
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/action")
    public String putMethodName(@RequestBody UsersApprovalDto dto) {
        
        String response = userRegistarService.adminApproved(dto);
        
        return response;
    }

    @GetMapping("/allUsers")
    public ResponseEntity<?> getMethodName() {
        List<LoginResponse> responses  = userRegistarService.getAllUsers();
        return ResponseEntity.ok(responses);
    }
    

}
