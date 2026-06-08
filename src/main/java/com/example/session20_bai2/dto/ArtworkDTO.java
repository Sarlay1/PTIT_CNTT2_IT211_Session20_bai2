package com.example.session20_bai2.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ArtworkDTO {

    private Long id;
    private String title;
    private String description;
}