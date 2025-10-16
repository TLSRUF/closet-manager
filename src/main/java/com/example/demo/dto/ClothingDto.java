package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClothingDto {
    private Long id;
    private String season;
    private String type;
    private String color;
    private String imageUrl;
    private String location;
}
