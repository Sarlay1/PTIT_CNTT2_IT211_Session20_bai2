package com.example.session20_bai2.service;

import com.example.session20_bai2.dto.AuthResponse;
import com.example.session20_bai2.dto.LoginRequest;
import com.example.session20_bai2.entity.Account;
import com.example.session20_bai2.entity.TokenSession;
import com.example.session20_bai2.repository.AccountRepository;
import com.example.session20_bai2.repository.TokenSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AccountRepository accountRepository;
    private final TokenSessionRepository tokenRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Account account =
                accountRepository
                        .findByUsername(
                                request.getUsername()
                        )
                        .orElseThrow();

        String accessToken =
                jwtService.generateToken(account);

        String refreshToken =
                jwtService.generateRefreshToken(account);

        tokenRepository.save(
                TokenSession.builder()
                        .refreshTokenValue(refreshToken)
                        .isExpired(false)
                        .isRevoked(false)
                        .account(account)
                        .build()
        );

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}