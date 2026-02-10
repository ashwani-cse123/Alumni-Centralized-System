package com.alumni.Alumni.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alumni.Alumni.entity.Comment;
import com.alumni.Alumni.entity.Post;

import java.util.List;


@Repository
public interface CommentRepository extends JpaRepository<Comment,Long>{

    List<Comment> findByPost(Post post);

}
