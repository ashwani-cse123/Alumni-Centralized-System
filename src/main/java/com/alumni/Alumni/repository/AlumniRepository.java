package com.alumni.Alumni.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alumni.Alumni.entity.Alumini;

@Repository
public interface AlumniRepository extends JpaRepository<Alumini,Long>{

    Alumini findByUsersId(Long userId);


}
