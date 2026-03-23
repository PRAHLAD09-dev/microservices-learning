package com.prahlad.userservice.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prahlad.userservice.model.User;
import com.prahlad.userservice.services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController 
{

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) 
    {
        return userService.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) 
    {
        return userService.login(user.getEmail(), user.getPassword());
    }
}