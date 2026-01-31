package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.AuthDto;

public interface UserService {
    AuthDto.AuthResponse register(AuthDto.RegisterRequest request);

    AuthDto.AuthResponse login(AuthDto.LoginRequest request);
}
