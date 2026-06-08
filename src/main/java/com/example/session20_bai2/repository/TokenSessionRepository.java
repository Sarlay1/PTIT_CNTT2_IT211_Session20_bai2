package com.example.session20_bai2.repository;

import com.example.session20_bai2.entity.Account;
import com.example.session20_bai2.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TokenSessionRepository extends JpaRepository<TokenSession,Long> {

    List<TokenSession> findByAccount(Account account);

    Optional<TokenSession> findByRefreshTokenValue(String token);
}