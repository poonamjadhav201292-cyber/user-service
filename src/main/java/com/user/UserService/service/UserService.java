package com.user.UserService.service;



import com.user.UserService.entities.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    List<User> getAlluser();
    User getUser(String userid);
}

