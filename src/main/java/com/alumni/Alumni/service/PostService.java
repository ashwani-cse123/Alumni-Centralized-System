package com.alumni.Alumni.service;

import java.util.List;

import com.alumni.Alumni.dto.CommentDto;
import com.alumni.Alumni.dto.PostRequstDto;
import com.alumni.Alumni.entity.Post;
import com.alumni.Alumni.responseDto.AllPostResponse;
import com.alumni.Alumni.responseDto.CommentResponse;
import com.alumni.Alumni.responseDto.LikeResponse;
import com.alumni.Alumni.responseDto.PostRespone;

public interface PostService {

    PostRespone creatNewPost(Long userId,PostRequstDto postRequstDto);

    List<Post> getPostByUserId(Long userId);

    List<AllPostResponse> getAllPost();

    List<CommentResponse> getCommentByPostId(Long postId);

    LikeResponse likeOrUnlikePost(Long postId, Long userId);

    String deletePostByUserId(Long postId, Long userId);

    CommentResponse commentOnPost(Long postId, Long userId, CommentDto commentRequestDto);

}
