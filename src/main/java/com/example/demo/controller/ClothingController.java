package com.example.demo.controller;

import com.example.demo.dto.ClothingDto;
import com.example.demo.service.ClothingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clothing")
public class ClothingController {

    @Autowired
    private ClothingService clothingService;

    @GetMapping("/list")
    public String listClothing(Model model) {
        List<ClothingDto> clothingList = clothingService.getAllClothing();
        model.addAttribute("clothingList", clothingList);
        return "clothing/list";
    }

    @GetMapping("/add")
    public String addClothingForm(Model model) {
        model.addAttribute("clothing", new ClothingDto());
        return "clothing/add";
    }

    @PostMapping("/add")
    public String addClothing(@ModelAttribute ClothingDto clothingDto) {
        clothingService.saveClothing(clothingDto);
        return "redirect:/clothing/list";
    }

    @GetMapping("/edit/{id}")
    public String editClothingForm(@PathVariable Long id, Model model) {
        clothingService.getClothingById(id).ifPresent(clothingDto -> model.addAttribute("clothing", clothingDto));
        return "clothing/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateClothing(@PathVariable Long id, @ModelAttribute ClothingDto clothingDto) {
        clothingService.updateClothing(id, clothingDto);
        return "redirect:/clothing/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteClothing(@PathVariable Long id) {
        clothingService.deleteClothing(id);
        return "redirect:/clothing/list";
    }
}
