package com.alumni.Alumni.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alumni.Alumni.entity.Admin;

@Repository
public interface AdminRepostory extends JpaRepository<Admin,Long>{

    Optional<Admin> findByUsersId(Long userId);

}
