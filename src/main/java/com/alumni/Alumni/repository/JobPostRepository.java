package com.alumni.Alumni.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.alumni.Alumni.entity.JobPost;
import com.alumni.Alumni.entity.Users;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost,Long>{

    List<JobPost> findByCreatedBy(Users users);

}
