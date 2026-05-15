package com.smartestate.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartestate.model.Role;
import com.smartestate.model.User;
import com.smartestate.repository.UserRepository;
import com.smartestate.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        // Keep test endpoint behavior predictable when role is omitted.
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

