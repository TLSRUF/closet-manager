package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LaundryDto {
    private Long id;
    private Long clothingId;
    private LocalDate laundryDate;
}
