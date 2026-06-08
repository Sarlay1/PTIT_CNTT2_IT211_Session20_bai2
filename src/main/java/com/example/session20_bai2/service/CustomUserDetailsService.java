package com.example.session20_bai2.service;

import com.example.session20_bai2.entity.Account;
import com.example.session20_bai2.entity.Role;
import com.example.session20_bai2.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {

    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(
            String username
    ) {

        Account account = accountRepository
                .findByUsername(username)
                .orElseThrow();

        Collection<? extends GrantedAuthority> authorities =
                account.getRoles()
                        .stream()
                        .map(Role::getRoleName)
                        .map(SimpleGrantedAuthority::new)
                        .toList();
        return new User(
                account.getUsername(),
                account.getPassword(),
                authorities
        );
    }
}