package com.alumni.Alumni.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alumni.Alumni.dto.StudentProfileDto;
import com.alumni.Alumni.service.StudentService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PutMapping("/updateProfile/{UserId}")
    public String putMethodName(@PathVariable Long UserId, @RequestBody StudentProfileDto dto) {
        String reponse = studentService.updateStudentProfile(UserId, dto);
        return reponse;
    }

    @GetMapping("/getStudentProfile/{userId}")
    public ResponseEntity<?> getMethodName(@PathVariable Long userId) {
        return ResponseEntity.ok(studentService.getStudentProfile(userId));
    }
    

}
