package com.smartestate.mapper;

import java.time.Instant;

import org.springframework.stereotype.Component;

import com.smartestate.dto.auth.UserResponse;
import com.smartestate.model.Role;
import com.smartestate.model.User;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        String[] names = splitName(user.getFullName());
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(names[0])
                .lastName(names[1])
                .role(user.getRole() == Role.ADMIN ? "admin" : "user")
                .phone(user.getPhone())
                .createdAt(Instant.now().toString())
                .build();
    }

    public String combineName(String firstName, String lastName) {
        return (firstName + " " + lastName).trim();
    }

    private String[] splitName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return new String[] { "User", "" };
        }
        String trimmed = fullName.trim();
        int space = trimmed.indexOf(' ');
        if (space < 0) {
            return new String[] { trimmed, "" };
        }
        return new String[] { trimmed.substring(0, space), trimmed.substring(space + 1).trim() };
    }
}
