package com.surya.oms.service;

import com.surya.oms.dto.AuthResponse;
import com.surya.oms.dto.LoginRequest;
import com.surya.oms.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
