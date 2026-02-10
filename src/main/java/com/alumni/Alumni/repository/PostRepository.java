package com.alumni.Alumni.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.alumni.Alumni.entity.Post;
import com.alumni.Alumni.entity.Users;

import java.util.List;
import java.util.Optional;


@Repository
public interface PostRepository extends JpaRepository<Post,Long>{

    List<Post> findByUser(Users user);

    Optional<Post> findByIdAndUserId(Long postId, Long userId);

}
