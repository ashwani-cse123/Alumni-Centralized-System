package com.alumni.Alumni.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alumni.Alumni.service.FollowFollowingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;






@RestController
@RequestMapping("/api/v1/followFollowing")
@CrossOrigin("*")
public class FollowFollowingController {

    @Autowired
    private FollowFollowingService followFollowingService;
    
    @PostMapping("/sendRequest/{senderId}/{reciverId}")
    public ResponseEntity<?> postMethodName(@PathVariable Long senderId, @PathVariable Long reciverId) {
        
        return ResponseEntity.ok(followFollowingService.sendFollowRequsst(senderId, reciverId));
    }
    
    @PostMapping("/acceptRequest/{requestId}/{reciverId}")
    public ResponseEntity<?> acceptRequest(@PathVariable Long requestId, @PathVariable Long reciverId) {
        
        return ResponseEntity.ok(followFollowingService.acceptFollowRequest(requestId, reciverId));
    }

    @PostMapping("/rejectRequest/{requestId}/{reciverId}")
    public ResponseEntity<?> rejectRequest(@PathVariable Long requestId, @PathVariable Long reciverId) {
        
        return ResponseEntity.ok(followFollowingService.rejectFollowRequest(requestId, reciverId));
    }
    
    @DeleteMapping("/unFollow/{senderId}/{reciverId}")
    public ResponseEntity<?> unfollow(@PathVariable Long senderId, @PathVariable Long reciverId){
        return ResponseEntity.ok(followFollowingService.unfollow(senderId, reciverId));
    }

    @GetMapping("/getAllFollowRequest/{reciverId}")
    public ResponseEntity<?> getAllFollowRequest(@PathVariable Long reciverId) {
        return ResponseEntity.ok(followFollowingService.getAllFollowRequest(reciverId));
    }

    @GetMapping("/getFollowing/{senderId}")
    public ResponseEntity<?> getFollowing(@PathVariable Long senderId) {
        return ResponseEntity.ok(followFollowingService.getFollowing(senderId));
    }

     @GetMapping("/getFollowers/{reciverId}")
    public ResponseEntity<?> getFollowers(@PathVariable Long reciverId) {
        return ResponseEntity.ok(followFollowingService.getFollowers(reciverId));
    }
    
    @GetMapping("/getFollowRequest-status/{senderId}/{reciverId}")
    public ResponseEntity<?> getMethodName(@PathVariable Long senderId, @PathVariable Long reciverId) {
        return ResponseEntity.ok(followFollowingService.getStatusBySenderIdAndReciverId(senderId, reciverId));
    }
    
    
    

}
