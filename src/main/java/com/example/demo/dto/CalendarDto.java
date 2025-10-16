package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CalendarDto {
    private Long id;
    private LocalDate date;
    private Long userId;
    private Long outfitId;
}
