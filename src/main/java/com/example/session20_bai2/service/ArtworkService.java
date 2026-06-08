package com.example.session20_bai2.service;

import com.example.session20_bai2.dto.ArtworkDTO;
import com.example.session20_bai2.entity.Account;
import com.example.session20_bai2.entity.Artwork;
import com.example.session20_bai2.repository.AccountRepository;
import com.example.session20_bai2.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final AccountRepository accountRepository;

    public List<ArtworkDTO> getArtworks() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username =
                authentication.getName();

        Account account =
                accountRepository
                        .findByUsername(username)
                        .orElseThrow();

        List<String> roles =
                authentication
                        .getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList();

        List<Artwork> artworks =
                artworkRepository.findAll();

        Stream<Artwork> stream =
                artworks.stream();

        if(roles.contains("ROLE_ADMIN")){

            return stream
                    .map(this::toDto)
                    .toList();
        }

        return stream
                .filter(a ->
                        Boolean.TRUE.equals(a.getIsPublished())
                                ||
                                a.getOwner()
                                 .getId()
                                 .equals(account.getId())
                )
                .map(this::toDto)
                .toList();
    }

    private ArtworkDTO toDto(Artwork artwork){

        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .build();
    }
}