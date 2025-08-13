package com.security_project.security.controller;

import com.security_project.security.entity.User;
//import com.security_project.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

//    @Autowired
//    private UserService userService;

    @GetMapping("/")
    public String hello(){

        return "Hello, Ninjas";
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
    public String userEndpoint(){
        return "Hello, User";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminEndpoint(){

        return "Hello, Admin";
    }

//    @GetMapping("/users")
//    public List<User> getAllUsers(){
//
//        return userService.gatAllUsers();
//    }
}
