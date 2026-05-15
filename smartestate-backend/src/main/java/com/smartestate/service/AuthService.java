package com.smartestate.service;

import com.smartestate.dto.auth.AuthResponse;
import com.smartestate.dto.auth.LoginRequest;
import com.smartestate.dto.auth.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
