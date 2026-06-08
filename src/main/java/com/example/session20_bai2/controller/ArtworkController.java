package com.example.session20_bai2.controller;

import com.example.session20_bai2.dto.ArtworkDTO;
import com.example.session20_bai2.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public List<ArtworkDTO> getAll(){

        return artworkService.getArtworks();
    }
}