package com.smartestate.service;

import java.util.List;

import com.smartestate.model.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
}

