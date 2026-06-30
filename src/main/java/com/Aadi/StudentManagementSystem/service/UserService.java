package com.Aadi.StudentManagementSystem.service;

import com.Aadi.StudentManagementSystem.entity.User;

public interface UserService {
    User findByUsername(String username);
}