package com.Aadi.StudentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Aadi.StudentManagementSystem.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUsername(String username);
}