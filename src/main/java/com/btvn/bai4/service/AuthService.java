package com.btvn.bai4.service;

import com.btvn.bai4.dto.AuthResponse;
import com.btvn.bai4.dto.LoginRequest;
import com.btvn.bai4.entity.User;

public interface AuthService {
    String register(User user);
    AuthResponse login(LoginRequest request);

}
