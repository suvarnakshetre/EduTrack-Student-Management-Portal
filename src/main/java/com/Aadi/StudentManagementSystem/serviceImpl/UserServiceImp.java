package com.Aadi.StudentManagementSystem.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Aadi.StudentManagementSystem.entity.User;
import com.Aadi.StudentManagementSystem.repository.UserRepository;
import com.Aadi.StudentManagementSystem.service.UserService;

@Service
public class UserServiceImp  implements UserService {
	
	@Autowired
    private UserRepository userRepository;

	@Override
	public User findByUsername(String username) {
		// TODO Auto-generated method stub
		return null;
	}

}
