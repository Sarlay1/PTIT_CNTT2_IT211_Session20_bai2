package com.example.session20_bai2.service;

import com.example.session20_bai2.entity.Account;
import com.example.session20_bai2.entity.Role;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JwtService {

    private final String SECRET =
            "gallerygallerygallerygallerygallerygallerygallery";

    public String generateToken(Account account){

        Map<String,Object> claims = new HashMap<>();

        List<String> roles = account.getRoles()
                .stream()
                .map(Role::getRoleName)
                .toList();

        claims.put("roles", roles);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(account.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 15
                        )
                )
                .signWith(
                        Keys.hmacShaKeyFor(
                                SECRET.getBytes()
                        ),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }

    public String generateRefreshToken(Account account){

        return UUID.randomUUID().toString();
    }
}