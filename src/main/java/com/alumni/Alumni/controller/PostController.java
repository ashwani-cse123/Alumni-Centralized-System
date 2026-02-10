package com.alumni.Alumni.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alumni.Alumni.dto.CommentDto;
import com.alumni.Alumni.dto.PostRequstDto;
import com.alumni.Alumni.responseDto.CommentResponse;
import com.alumni.Alumni.responseDto.LikeResponse;
import com.alumni.Alumni.responseDto.PostRespone;
import com.alumni.Alumni.service.PostService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/post")
public class PostController {

    @Autowired
    private PostService postservice;

    @PostMapping("/creatPost/{userId}")
    public ResponseEntity<?> createPost(@PathVariable Long userId, @RequestBody PostRequstDto postRequstDto) {
        PostRespone respone = postservice.creatNewPost(userId, postRequstDto);

        return ResponseEntity.ok(respone);
    }

    @PostMapping("/likeOrdislike/{postId}/{userId}")
    public ResponseEntity<?> likeOrDislikePost(@PathVariable Long postId, @PathVariable Long userId) {
        LikeResponse response = postservice.likeOrUnlikePost(postId, userId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/comment/{postId}/{userId}")
    public ResponseEntity<?> commentPost(@PathVariable Long postId, @PathVariable Long userId,
            @RequestBody CommentDto commentDto) {
        CommentResponse response = postservice.commentOnPost(postId, userId, commentDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getPostByUserId/{userId}")
    public ResponseEntity<?> getPostBYUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(postservice.getPostByUserId(userId));
    }
    
    @GetMapping("/getAllPost")
    public ResponseEntity<?> getallpost() {
        return ResponseEntity.ok(postservice.getAllPost());
    }
    
    @GetMapping("/getAllComment-formPost/{postId}")
    public ResponseEntity<?> getCommentBypostId(@PathVariable Long postId) {
        return ResponseEntity.ok(postservice.getCommentByPostId(postId));
    }
    
    @DeleteMapping("/deletePostByPostId-userId/{postId}/{userId}")
        public String deletePostByPostId(@PathVariable Long postId, @PathVariable Long userId){
            return postservice.deletePostByUserId(postId, userId);
        }
    

}
