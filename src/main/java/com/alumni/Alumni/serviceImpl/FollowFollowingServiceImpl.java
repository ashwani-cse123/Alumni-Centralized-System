package com.alumni.Alumni.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumni.Alumni.entity.FollowFollowing;
import com.alumni.Alumni.entity.Users;
import com.alumni.Alumni.enums.FollowRequstStatus;
import com.alumni.Alumni.repository.FollowFollowingRepository;
import com.alumni.Alumni.repository.UsersRepository;
import com.alumni.Alumni.responseDto.AllFollowerRequestByUserid;
import com.alumni.Alumni.responseDto.FollowStatusResponse;
import com.alumni.Alumni.responseDto.FollowerFollowingResponse;
import com.alumni.Alumni.service.FollowFollowingService;

@Service
public class FollowFollowingServiceImpl implements FollowFollowingService{

    @Autowired
    private FollowFollowingRepository followFollowingRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public String sendFollowRequsst(Long senderId, Long reciverId) {
        if(senderId.equals(reciverId)){
            return "you dont follow your self";
        }
        Optional<Users> sender = usersRepository.findById(senderId);
        Optional<Users> reciver = usersRepository.findById(reciverId);
        if(sender.isEmpty() || reciver.isEmpty()){
            return "there is no sender id and reciver id";
        }
        if(followFollowingRepository.findBySenderIdAndReciverId(senderId, reciverId).isPresent()){
            return "request allready send..";
        }
        FollowFollowing followFollowing = new FollowFollowing();
        followFollowing.setCreatedAt(LocalDateTime.now());
        followFollowing.setStatus(FollowRequstStatus.PENDING);
        followFollowing.setSender(sender.get());
        followFollowing.setReciver(reciver.get());

        followFollowingRepository.save(followFollowing);
        return "follow  request send..";
    }

    @Override
    public String acceptFollowRequest(Long requestId, Long userId) {
        Optional<FollowFollowing> request = followFollowingRepository.findById(requestId);
        if(request.isEmpty()){
            return "No request";
        }
        if(!request.get().getReciver().getId().equals(userId)){
            return "You Dont Acept";
        }
        request.get().setStatus(FollowRequstStatus.ACCEPTED);
        followFollowingRepository.save(request.get());
        return "Accepted";
    }

    @Override
    public String rejectFollowRequest(Long requestId, Long userId) {
        Optional<FollowFollowing> request = followFollowingRepository.findById(requestId);
        if(request.isEmpty()){
            return "No request";
        }
        if(!request.get().getReciver().getId().equals(userId)){
            return "You Dont Reject Request";
        }
        request.get().setStatus(FollowRequstStatus.REJECTED);
        followFollowingRepository.save(request.get());
        return "Rejected";
    }

    @Override
    public List<FollowerFollowingResponse> getFollowers(Long userId) {
        List<FollowFollowing> allFollower = followFollowingRepository.findByReciverIdAndStatus(userId, FollowRequstStatus.ACCEPTED);
        return allFollower.stream().map(follower ->{
            FollowerFollowingResponse response = new FollowerFollowingResponse();
            response.setId(follower.getSender().getId());
            response.setName(follower.getSender().getName());

            return response;

        }).toList();
    }

    @Override
    public List<FollowerFollowingResponse> getFollowing(Long userId) {
        List<FollowFollowing> allFollowing = followFollowingRepository.findBySenderIdAndStatus(userId, FollowRequstStatus.ACCEPTED);
        return allFollowing.stream().map(follower ->{
            FollowerFollowingResponse response = new FollowerFollowingResponse();
            response.setId(follower.getReciver().getId());
            response.setName(follower.getReciver().getName());

            return response;

        }).toList();
    }

    @Override
    public String unfollow(Long senderId, Long receiverId) {
        FollowFollowing followFollowing = followFollowingRepository.findBySenderIdAndReciverId(senderId, receiverId).get();
        if(followFollowing==null){
            return "Not exist";
        }
        followFollowingRepository.delete(followFollowing);
        return "unfollow succesfull";
    }

    @Override
    public List<AllFollowerRequestByUserid> getAllFollowRequest(Long userId) {
        Users users = usersRepository.findById(userId).orElseThrow(()-> new RuntimeException("user not found.."));
        List<FollowFollowing> followRequest = followFollowingRepository.findByReciverIdAndStatus(userId, FollowRequstStatus.PENDING);
        return followRequest.stream().map(follower->{
            AllFollowerRequestByUserid response = new AllFollowerRequestByUserid();
            response.setRequestId(follower.getId());
            response.setSenderId(follower.getSender().getId());
            response.setSenderName(follower.getSender().getName());
            
            return response;
        }).toList();
       
    }

    @Override
    public FollowStatusResponse getStatusBySenderIdAndReciverId(Long senderId,Long reciverId) {
        FollowFollowing followFollowing = followFollowingRepository.findBySenderIdAndReciverId(senderId, reciverId).get();
        FollowStatusResponse response = new FollowStatusResponse();
        if(followFollowing==null){
           throw new RuntimeException("exeption accured");
        }
        if(followFollowing.getStatus()==FollowRequstStatus.PENDING){
         response.setMessage("Request is Pending");
         response.setStatus(followFollowing.getStatus().toString());
        }else{
            response.setMessage("Request is Accepted");
         response.setStatus(followFollowing.getStatus().toString());
        }
        
        return response;
    }

}
