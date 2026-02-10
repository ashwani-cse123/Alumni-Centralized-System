package com.alumni.Alumni.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumni.Alumni.dto.AlumniProfileDto;
import com.alumni.Alumni.entity.Alumini;
import com.alumni.Alumni.entity.Users;
import com.alumni.Alumni.enums.UserStatus;
import com.alumni.Alumni.repository.AlumniRepository;
import com.alumni.Alumni.repository.UsersRepository;
import com.alumni.Alumni.service.AlumniService;

@Service
public class AlumniServiceImpl implements AlumniService{

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private AlumniRepository aluminiRepository;

    @Override
    public String updateAlumniProfile(Long userId, AlumniProfileDto alumniProfileDto) throws Exception{
        Optional<Users> users = usersRepository.findById(userId);
        if(users.isEmpty()){
            throw new RuntimeException("User is not find..");
        }
        if(users.get().getUserStatus()==UserStatus.PENDING){
            throw new RuntimeException("Wait for admin approval...");
        }

        Alumini alumni = aluminiRepository.findByUsersId(userId);
        if(alumni!=null){
            if(alumniProfileDto.getName()!=null){
                users.get().setName(alumniProfileDto.getName());
                usersRepository.save(users.get());
            }   
        alumni.setBatch(alumniProfileDto.getBatch());
        alumni.setBranch(alumniProfileDto.getBranch());
        alumni.setCompany(alumniProfileDto.getCompany());
        alumni.setDesignation(alumniProfileDto.getDesignation());
        alumni.setImageUrl(alumniProfileDto.getImageUrl());
        alumni.setLinkedinUrl(alumniProfileDto.getLinkedinUrl());
        alumni.setUsers(users.get());
        aluminiRepository.save(alumni); 
        }else{
        Alumini alumini = new Alumini();
          if(alumniProfileDto.getName()!=null){
                users.get().setName(alumniProfileDto.getName());
                usersRepository.save(users.get());
            }   
        alumini.setBatch(alumniProfileDto.getBatch());
        alumini.setBranch(alumniProfileDto.getBranch());
        alumini.setCompany(alumniProfileDto.getCompany());
        alumini.setDesignation(alumniProfileDto.getDesignation());
        alumini.setImageUrl(alumniProfileDto.getImageUrl());
        alumini.setLinkedinUrl(alumniProfileDto.getLinkedinUrl());
        alumini.setUsers(users.get());
        aluminiRepository.save(alumini);
        }

       
        return "alumni update successfully..";
    }

    @Override
    public AlumniProfileDto getAluminiByUserId(Long userId) {
        Alumini getAlumini = aluminiRepository.findByUsersId(userId);
        AlumniProfileDto response = new AlumniProfileDto();
        if(getAlumini==null){
            return response;
        }
        response.setBatch(getAlumini.getBatch());
        response.setBranch(getAlumini.getBranch());
        response.setCompany(getAlumini.getCompany());
        response.setDesignation(getAlumini.getDesignation());
        response.setImageUrl(getAlumini.getImageUrl());
        response.setLinkedinUrl(getAlumini.getLinkedinUrl());
        return response;
    }

}
