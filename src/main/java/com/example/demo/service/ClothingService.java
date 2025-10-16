package com.example.demo.service;

import com.example.demo.entity.Clothing;
import com.example.demo.repository.ClothingRepository;
import com.example.demo.dto.ClothingDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClothingService {

    @Autowired
    private ClothingRepository clothingRepository;

    public ClothingDto saveClothing(ClothingDto clothingDto) {
        Clothing clothing = new Clothing();
        clothing.setSeason(clothingDto.getSeason());
        clothing.setType(clothingDto.getType());
        clothing.setColor(clothingDto.getColor());
        clothing.setImageUrl(clothingDto.getImageUrl());
        clothing.setLocation(clothingDto.getLocation());
        Clothing savedClothing = clothingRepository.save(clothing);
        clothingDto.setId(savedClothing.getId());
        return clothingDto;
    }

    public List<ClothingDto> getAllClothing() {
        return clothingRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<ClothingDto> getClothingById(Long id) {
        return clothingRepository.findById(id).map(this::convertToDto);
    }

    public ClothingDto updateClothing(Long id, ClothingDto clothingDto) {
        return clothingRepository.findById(id).map(clothing -> {
            clothing.setSeason(clothingDto.getSeason());
            clothing.setType(clothingDto.getType());
            clothing.setColor(clothingDto.getColor());
            clothing.setImageUrl(clothingDto.getImageUrl());
            clothing.setLocation(clothingDto.getLocation());
            Clothing updatedClothing = clothingRepository.save(clothing);
            return convertToDto(updatedClothing);
        }).orElse(null);
    }

    public void deleteClothing(Long id) {
        clothingRepository.deleteById(id);
    }

    private ClothingDto convertToDto(Clothing clothing) {
        ClothingDto dto = new ClothingDto();
        dto.setId(clothing.getId());
        dto.setSeason(clothing.getSeason());
        dto.setType(clothing.getType());
        dto.setColor(clothing.getColor());
        dto.setImageUrl(clothing.getImageUrl());
        dto.setLocation(clothing.getLocation());
        return dto;
    }
}
