package com.Aadi.StudentManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.Aadi.StudentManagementSystem.entity.User;
import com.Aadi.StudentManagementSystem.repository.UserRepository;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String openLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        User user = userRepository.findByUsername(username);

        if (user != null &&
            user.getPassword().equals(password)) {

            return "redirect:/students";
        }

        model.addAttribute("error",
                "Invalid Username or Password");
        return "login";
    }
}