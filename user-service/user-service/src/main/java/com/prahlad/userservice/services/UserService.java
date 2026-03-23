package com.prahlad.userservice.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.prahlad.userservice.model.User;

@Service
public class UserService 
{

    private List<User> users = new ArrayList<>();
    private Long idCounter = 1L;

    public User register(User user) 
    {
        user.setId(idCounter++);
        users.add(user);
        return user;
    }


    public User login(String email, String password) 
    {
        return users.stream()
                .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }
}
