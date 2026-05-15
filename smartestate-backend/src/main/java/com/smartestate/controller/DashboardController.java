package com.smartestate.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartestate.dto.admin.DashboardStatsResponse;
import com.smartestate.repository.PropertyRepository;
import com.smartestate.repository.UserRepository;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    public DashboardController(UserRepository userRepository, PropertyRepository propertyRepository) {
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
    }

    @GetMapping("/stats")
    public DashboardStatsResponse stats() {
        long properties = propertyRepository.count();
        return new DashboardStatsResponse(
                userRepository.count(),
                properties,
                0,
                Math.max(0, properties / 5));
    }
}
