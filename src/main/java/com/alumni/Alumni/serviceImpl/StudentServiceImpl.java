package com.alumni.Alumni.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumni.Alumni.dto.StudentProfileDto;
import com.alumni.Alumni.entity.Student;
import com.alumni.Alumni.entity.Users;
import com.alumni.Alumni.repository.StudentRepository;
import com.alumni.Alumni.repository.UsersRepository;
import com.alumni.Alumni.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public String updateStudentProfile(Long usersId, StudentProfileDto studentProfileDto) {
        Optional<Student> student = studentRepository.findByUserId(usersId);
        if(student.isPresent()){
            Student updateStudent = student.get();
            updateStudent.setBranch(studentProfileDto.getBranch());
            updateStudent.setRollNo(studentProfileDto.getRollNo());
            updateStudent.setYear(studentProfileDto.getYear());
            updateStudent.setProfileStatus(usersRepository.findById(usersId).get().getUserStatus());
            updateStudent.setUser(usersRepository.findById(usersId).get());

            studentRepository.save(updateStudent);
            }else{
            Student student2 = new Student();
            student2.setBranch(studentProfileDto.getBranch());
            student2.setRollNo(studentProfileDto.getRollNo());
            student2.setYear(studentProfileDto.getYear());
            student2.setProfileStatus(usersRepository.findById(usersId).get().getUserStatus());
            student2.setUser(usersRepository.findById(usersId).get());

            studentRepository.save(student2);

        }
        return "student data is updated...";
    }

    @Override
    public StudentProfileDto getStudentProfile(Long userId) {
        Users users = usersRepository.findById(userId).get();
        if(users==null){
            throw new RuntimeException("user is not found");
        }
        StudentProfileDto response = new StudentProfileDto();
        response.setBranch(users.getStudent().getBranch());
        response.setRollNo(users.getStudent().getRollNo());
        response.setYear(users.getStudent().getYear());
        
        return response;
    }

}
