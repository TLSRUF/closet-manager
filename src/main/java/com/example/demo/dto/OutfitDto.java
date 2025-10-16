package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OutfitDto {
    private Long id;
    private String name;
    private Long userId;
    private List<Long> clothingIds;
    private boolean isPublic;
}
