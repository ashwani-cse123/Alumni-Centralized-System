package com.alumni.Alumni.service;

import com.alumni.Alumni.dto.StudentProfileDto;

public interface StudentService {

    String updateStudentProfile(Long usersId,StudentProfileDto studentProfileDto);

    StudentProfileDto getStudentProfile(Long userId);

}
