package com.sb.Assurance.service;

import com.sb.Assurance.dto.JwtResponse;
import com.sb.Assurance.dto.LoginRequest;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.SignupRequest;

public interface AuthService {
    JwtResponse login(LoginRequest request);
    MessageResponse registerAdmin(SignupRequest request);
}
