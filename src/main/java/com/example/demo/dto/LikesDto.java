package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LikesDto {
    private Long id;
    private Long userId;
    private Long postId;
}
