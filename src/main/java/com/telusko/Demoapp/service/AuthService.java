package com.telusko.Demoapp.service;

import com.telusko.Demoapp.payload.LoginDto;
import com.telusko.Demoapp.payload.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);

    String register(RegisterDto registerDto);
}
