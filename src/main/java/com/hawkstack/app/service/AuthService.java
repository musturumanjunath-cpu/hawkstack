package com.hawkstack.app.service;

import com.hawkstack.app.dto.AuthRequest;
import com.hawkstack.app.dto.AuthResponse;

public interface AuthService {
    String register(AuthRequest request);
    AuthResponse login(AuthRequest request);
}