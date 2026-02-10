package com.alumni.Alumni.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumni.Alumni.dto.LoginDto;
import com.alumni.Alumni.dto.UsersApprovalDto;
import com.alumni.Alumni.dto.UsersRegisterDto;
import com.alumni.Alumni.entity.Users;
import com.alumni.Alumni.enums.Role;
import com.alumni.Alumni.enums.UserStatus;
import com.alumni.Alumni.repository.UsersRepository;
import com.alumni.Alumni.responseDto.LoginResponse;
import com.alumni.Alumni.responseDto.UsersregistarResponse;
import com.alumni.Alumni.service.UsersRegistarService;

@Service
public class UserRegistarServiceImplementation implements UsersRegistarService{

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private FollowFollowingServiceImpl followFollowingServiceImpl;

    //password incoder baad me laga denge

    @Override
    public UsersregistarResponse registarUsers(UsersRegisterDto usersRegisterDto) throws Exception {
        
        Optional<Users> user = usersRepository.findByEmail(usersRegisterDto.getEmail());
         
         if(user.isPresent()){
            throw new RuntimeException("User is allready registerd ....");
         }
         if(usersRegisterDto.getRole()==Role.ADMIN){
            throw new RuntimeException("You not register as a Admin..");
        }

        Users users = new Users();
        users.setEmail(usersRegisterDto.getEmail());
        users.setName(usersRegisterDto.getName());
        users.setPassword(usersRegisterDto.getPassword());
        users.setUserStatus(UserStatus.PENDING);
        users.setRole(usersRegisterDto.getRole());

        Users savedUsers = usersRepository.save(users);

        UsersregistarResponse usersResponseDto = new UsersregistarResponse();
        usersResponseDto.setName(savedUsers.getName());
        usersResponseDto.setId(savedUsers.getId());
        usersResponseDto.setRole(savedUsers.getRole());
        usersResponseDto.setCreatedAt(savedUsers.getCreatedAt());
        usersResponseDto.setEmail(savedUsers.getEmail());
        usersResponseDto.setUserStatus(savedUsers.getUserStatus());

        return usersResponseDto;
        
    }

    @Override
    public LoginResponse loginUser(LoginDto loginDto) throws Exception{
        Optional<Users> users = usersRepository.findByEmail(loginDto.getEmail());
        if(users.isEmpty()){
            throw new RuntimeException("User is not registar plese register first...");
        }
        if(!users.get().getEmail().equals(loginDto.getEmail()) && users.get().getPassword().equals(loginDto.getPassword())){
           throw new RuntimeException("Invalid emailId....");
        }
        if(users.get().getEmail().equals(loginDto.getEmail()) && !users.get().getPassword().equals(loginDto.getPassword())){
            throw new RuntimeException("Invalid password");
        }
        if(users.get().getUserStatus()!=UserStatus.APPROVED){
            throw new RuntimeException("Admin approval is reqired...");
        }
        if(users.get().getEmail().equals(loginDto.getEmail()) && users.get().getPassword().equals(loginDto.getPassword())){
            Users existUsers = users.get();
            LoginResponse response = new LoginResponse();
            response.setEmail(existUsers.getEmail());
            response.setName(existUsers.getName());
            response.setRole(existUsers.getRole());
            response.setCreatedAt(existUsers.getCreatedAt());
            response.setId(existUsers.getId());
            response.setUserStatus(existUsers.getUserStatus());

            return response;
        }
        throw new RuntimeException("Server hai down hai dost...");
    }

    @Override
    public String adminApproved(UsersApprovalDto usersApprovalDto) {
        Optional<Users> statsUsers = usersRepository.findById(usersApprovalDto.getUserId());
        if(statsUsers.isEmpty()){
            return "User is not found...";
        }
        statsUsers.get().setUserStatus(usersApprovalDto.getStatus());
        usersRepository.save(statsUsers.get());
        return "Admin successfull approved..+";
    }

    @Override
    public List<LoginResponse> getAllUsers() {
        List<Users> users = usersRepository.findAll();
        return users.stream().map(user -> {
            LoginResponse dto = new LoginResponse();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());
            dto.setUserStatus(user.getUserStatus());
            dto.setCreatedAt(user.getCreatedAt());
            dto.setFollowers(followFollowingServiceImpl.getFollowers(user.getId()).size());
            return dto;
        }).toList();
    }

}
