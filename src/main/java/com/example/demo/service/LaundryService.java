package com.example.demo.service;

import com.example.demo.entity.Clothing;
import com.example.demo.entity.Laundry;
import com.example.demo.repository.ClothingRepository;
import com.example.demo.repository.LaundryRepository;
import com.example.demo.dto.LaundryDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LaundryService {

    @Autowired
    private LaundryRepository laundryRepository;

    @Autowired
    private ClothingRepository clothingRepository;

    public LaundryDto saveLaundry(LaundryDto laundryDto) {
        Laundry laundry = new Laundry();
        laundry.setLaundryDate(laundryDto.getLaundryDate());
        if (laundryDto.getClothingId() != null) {
            clothingRepository.findById(laundryDto.getClothingId()).ifPresent(laundry::setClothing);
        }
        Laundry savedLaundry = laundryRepository.save(laundry);
        laundryDto.setId(savedLaundry.getId());
        return laundryDto;
    }

    public List<LaundryDto> getAllLaundry() {
        return laundryRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<LaundryDto> getLaundryById(Long id) {
        return laundryRepository.findById(id).map(this::convertToDto);
    }

    public LaundryDto updateLaundry(Long id, LaundryDto laundryDto) {
        return laundryRepository.findById(id).map(laundry -> {
            laundry.setLaundryDate(laundryDto.getLaundryDate());
            if (laundryDto.getClothingId() != null) {
                clothingRepository.findById(laundryDto.getClothingId()).ifPresent(laundry::setClothing);
            }
            Laundry updatedLaundry = laundryRepository.save(laundry);
            return convertToDto(updatedLaundry);
        }).orElse(null);
    }

    public void deleteLaundry(Long id) {
        laundryRepository.deleteById(id);
    }

    private LaundryDto convertToDto(Laundry laundry) {
        LaundryDto dto = new LaundryDto();
        dto.setId(laundry.getId());
        dto.setLaundryDate(laundry.getLaundryDate());
        if (laundry.getClothing() != null) {
            dto.setClothingId(laundry.getClothing().getId());
        }
        return dto;
    }
}
