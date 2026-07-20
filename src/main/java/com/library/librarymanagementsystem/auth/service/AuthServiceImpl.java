package com.library.librarymanagementsystem.auth.service;

import com.library.librarymanagementsystem.auth.dto.AuthResponse;
import com.library.librarymanagementsystem.auth.dto.LoginRequest;
import com.library.librarymanagementsystem.auth.dto.RegisterRequest;
import com.library.librarymanagementsystem.entity.User;
import com.library.librarymanagementsystem.exception.DuplicateResourceException;
import com.library.librarymanagementsystem.repository.UserRepository;
import com.library.librarymanagementsystem.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;



    @Override
    public AuthResponse register(RegisterRequest request) {


        if (userRepository.existsByUsernameAndDeletedAtIsNull(
                request.username()
        )) {

            throw new DuplicateResourceException(
                    "Username already exists"
            );
        }



        User user = User.builder()

                .username(request.username())

                .passwordHash(
                        passwordEncoder.encode(
                                request.password()
                        )
                )

                .role(request.role())

                .build();



        User savedUser =
                userRepository.save(user);



        String token =
                jwtService.generateToken(savedUser);



        return new AuthResponse(token);
    }





    @Override
    public AuthResponse login(LoginRequest request) {


        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.username(),

                        request.password()
                )
        );



        User user =
                userRepository.findByUsernameAndDeletedAtIsNull(
                                request.username()
                        )
                        .orElseThrow();



        String token =
                jwtService.generateToken(user);



        return new AuthResponse(token);
    }
}