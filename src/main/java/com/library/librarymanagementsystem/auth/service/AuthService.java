package com.library.librarymanagementsystem.auth.service;

import com.library.librarymanagementsystem.auth.dto.AuthResponse;
import com.library.librarymanagementsystem.auth.dto.LoginRequest;
import com.library.librarymanagementsystem.auth.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}