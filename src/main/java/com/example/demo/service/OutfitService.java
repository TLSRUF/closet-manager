package com.example.demo.service;

import com.example.demo.entity.Clothing;
import com.example.demo.entity.Outfit;
import com.example.demo.entity.User;
import com.example.demo.repository.ClothingRepository;
import com.example.demo.repository.OutfitRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.OutfitDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OutfitService {

    @Autowired
    private OutfitRepository outfitRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClothingRepository clothingRepository;

    public OutfitDto saveOutfit(OutfitDto outfitDto) {
        Outfit outfit = new Outfit();
        outfit.setName(outfitDto.getName());
        outfit.setPublic(outfitDto.isPublic());

        if (outfitDto.getUserId() != null) {
            userRepository.findById(outfitDto.getUserId()).ifPresent(outfit::setUser);
        }

        if (outfitDto.getClothingIds() != null) {
            List<Clothing> clothes = outfitDto.getClothingIds().stream()
                    .map(clothingRepository::findById)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .collect(Collectors.toList());
            outfit.setClothes(clothes);
        }

        Outfit savedOutfit = outfitRepository.save(outfit);
        outfitDto.setId(savedOutfit.getId());
        return outfitDto;
    }

    public List<OutfitDto> getAllOutfits() {
        return outfitRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<OutfitDto> getOutfitById(Long id) {
        return outfitRepository.findById(id).map(this::convertToDto);
    }

    public OutfitDto updateOutfit(Long id, OutfitDto outfitDto) {
        return outfitRepository.findById(id).map(outfit -> {
            outfit.setName(outfitDto.getName());
            outfit.setPublic(outfitDto.isPublic());

            if (outfitDto.getUserId() != null) {
                userRepository.findById(outfitDto.getUserId()).ifPresent(outfit::setUser);
            }

            if (outfitDto.getClothingIds() != null) {
                List<Clothing> clothes = outfitDto.getClothingIds().stream()
                        .map(clothingRepository::findById)
                        .filter(Optional::isPresent)
                        .map(Optional::get)
                        .collect(Collectors.toList());
                outfit.setClothes(clothes);
            }

            Outfit updatedOutfit = outfitRepository.save(outfit);
            return convertToDto(updatedOutfit);
        }).orElse(null);
    }

    public void deleteOutfit(Long id) {
        outfitRepository.deleteById(id);
    }

    private OutfitDto convertToDto(Outfit outfit) {
        OutfitDto dto = new OutfitDto();
        dto.setId(outfit.getId());
        dto.setName(outfit.getName());
        if (outfit.getUser() != null) {
            dto.setUserId(outfit.getUser().getId());
        }
        if (outfit.getClothes() != null) {
            dto.setClothingIds(outfit.getClothes().stream().map(Clothing::getId).collect(Collectors.toList()));
        }
        dto.setPublic(outfit.isPublic());
        return dto;
    }
}
