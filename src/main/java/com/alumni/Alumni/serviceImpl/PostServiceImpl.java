package com.alumni.Alumni.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumni.Alumni.dto.CommentDto;
import com.alumni.Alumni.dto.PostRequstDto;
import com.alumni.Alumni.repository.CommentRepository;
import com.alumni.Alumni.repository.PostRepository;
import com.alumni.Alumni.repository.UsersRepository;
import com.alumni.Alumni.responseDto.AllPostResponse;
import com.alumni.Alumni.responseDto.CommentResponse;
import com.alumni.Alumni.responseDto.LikeResponse;
import com.alumni.Alumni.responseDto.LoginResponse;
import com.alumni.Alumni.responseDto.PostRespone;
import com.alumni.Alumni.service.PostService;
import com.alumni.Alumni.entity.Comment;
import com.alumni.Alumni.entity.Post;
import com.alumni.Alumni.entity.Users;
import com.alumni.Alumni.enums.UserStatus;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public PostRespone creatNewPost(Long userId, PostRequstDto postRequstDto) {
        Users user = usersRepository.findById(userId).get();
        if (user.getUserStatus() == UserStatus.PENDING || user.getUserStatus() == UserStatus.REJECTED) {
            throw new RuntimeException("plese wait when the admin can verify you...");
        }
        if (user == null) {
            throw new RuntimeException("Users is not found..");
        }
        Post newPost = new Post();
        newPost.setContent(postRequstDto.getContent());
        newPost.setImageUrl(postRequstDto.getImageUrl());
        newPost.setUser(user);

        Post savedPost = postRepository.save(newPost);
        PostRespone respone = new PostRespone();
        respone.setContent(savedPost.getContent());
        respone.setCreatedAt(savedPost.getCreatedAt());
        respone.setImageUrl(savedPost.getImageUrl());
        respone.setCommentCount(savedPost.getComments().size());
        respone.setLikeCount(savedPost.getLikedUsers().size());
        respone.setId(savedPost.getId());

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setName(savedPost.getUser().getName());
        loginResponse.setEmail(savedPost.getUser().getEmail());
        loginResponse.setId(savedPost.getUser().getId());

        respone.setUser(loginResponse);

        return respone;

    }

    @Override
    public LikeResponse likeOrUnlikePost(Long postId, Long userId) {

        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("there is no post.."));
        Users users = usersRepository.findById(userId).orElseThrow(() -> new RuntimeException("there is no user..."));
        if (users.getUserStatus() == UserStatus.PENDING || users.getUserStatus() == UserStatus.REJECTED) {
            throw new RuntimeException("plese wait when the admin can verify you...");
        }
        boolean liked;
        if (post.getLikedUsers().contains(users)) {
            post.getLikedUsers().remove(users);
            liked = false;

        } else {
            post.getLikedUsers().add(users);
            liked = true;
        }

        postRepository.save(post);

        LikeResponse response = new LikeResponse();
        response.setLiked(liked);
        response.setPostId(postId);
        response.setLikeCount(post.getLikedUsers().size());
        return response;
    }

    @Override
    public CommentResponse commentOnPost(Long postId, Long userId, CommentDto dto) {
        Users users = usersRepository.findById(userId).orElseThrow(() -> new RuntimeException("user no there ..."));
        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("post not there...."));
        if (users.getUserStatus() == UserStatus.PENDING || users.getUserStatus() == UserStatus.REJECTED) {
            throw new RuntimeException("plese wait when the admin can verify you...");
        }
        Comment newComment = new Comment();
        newComment.setCommentText(dto.getCommentText());
        newComment.setUser(users);
        newComment.setPost(post);

        Comment savedComment = commentRepository.save(newComment);
        CommentResponse response = new CommentResponse();
        response.setCommentText(savedComment.getCommentText());
        response.setCreatedAt(savedComment.getCreatedAt());
        response.setId(savedComment.getId());

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setEmail(savedComment.getUser().getEmail());
        loginResponse.setName(savedComment.getUser().getName());
        loginResponse.setRole(savedComment.getUser().getRole());
        loginResponse.setId(savedComment.getUser().getId());

        response.setUser(loginResponse);

        return response;
    }

    @Override
    public List<Post> getPostByUserId(Long userId) {
        Users users = usersRepository.findById(userId).get();
        return postRepository.findByUser(users);
    }

    @Override
    public List<AllPostResponse> getAllPost() {
        List<Post> getAllPosts = postRepository.findAll();
      return  getAllPosts.stream().map(getAllPost -> {
            boolean liked;
            if (getAllPost.getLikedUsers().contains(getAllPost.getUser())) {
                getAllPost.getLikedUsers().remove(getAllPost.getUser());
                liked = false;

            } else {
                getAllPost.getLikedUsers().add(getAllPost.getUser());
                liked = true;
            }
            AllPostResponse response = new AllPostResponse();
            response.setId(getAllPost.getId());
            response.setImageUrl(getAllPost.getImageUrl());
            response.setContent(getAllPost.getContent());
            response.setLikeByme(liked);
            response.setLikeCount(getAllPost.getLikedUsers().size());
            response.setUserName(getAllPost.getUser().getName());
            response.setUserEmail(getAllPost.getUser().getEmail());
            response.setUserid(getAllPost.getUser().getId());
            response.setCommentCount(getAllPost.getComments().size());

            return response;


        }).toList();
    }

    @Override
    public List<CommentResponse> getCommentByPostId(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(()-> new RuntimeException("there have no post..."));
        List<Comment> allComments = commentRepository.findByPost(post);
        return allComments.stream().map(comments ->{
            CommentResponse response = new CommentResponse();
            response.setCommentText(comments.getCommentText());
            response.setCreatedAt(comments.getCreatedAt());
            response.setId(comments.getId());
            
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setEmail(comments.getUser().getEmail());
            loginResponse.setId(comments.getUser().getId());
            loginResponse.setName(comments.getUser().getName());
            loginResponse.setRole(comments.getUser().getRole());
            loginResponse.setUserStatus(comments.getUser().getUserStatus());

            response.setUser(loginResponse);
            return response;

        }).toList();
    }

    @Override
    public String deletePostByUserId(Long postId, Long userId) {
         Optional<Post> post = postRepository.findByIdAndUserId(postId, userId);
         Users users = usersRepository.findById(userId).get();
        if(post==null || users ==null){
            return "there have no post from the user id and postid...";
        }
        postRepository.delete(post.get());
        return "delete succesfullly...";
    }

}
