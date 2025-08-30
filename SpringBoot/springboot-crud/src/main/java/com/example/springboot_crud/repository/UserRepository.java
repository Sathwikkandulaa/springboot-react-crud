package com.example.springboot_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springboot_crud.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
