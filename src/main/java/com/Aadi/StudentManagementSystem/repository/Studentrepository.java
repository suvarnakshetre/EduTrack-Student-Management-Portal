package com.Aadi.StudentManagementSystem.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Aadi.StudentManagementSystem.entity.Student;

@Repository
public interface Studentrepository extends JpaRepository<Student, Integer> {

    // search method
    List<Student> findByFirstNameContainingIgnoreCase(String keyword);

    // pagination (optional - JpaRepository already provides this)
    Page<Student> findAll(Pageable pageable);
}