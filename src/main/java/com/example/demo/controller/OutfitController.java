package com.example.demo.controller;

import com.example.demo.dto.ClothingDto;
import com.example.demo.dto.OutfitDto;
import com.example.demo.service.ClothingService;
import com.example.demo.service.OutfitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/outfit")
public class OutfitController {

    @Autowired
    private OutfitService outfitService;

    @Autowired
    private ClothingService clothingService;

    @GetMapping("/list")
    public String listOutfits(Model model) {
        List<OutfitDto> outfitList = outfitService.getAllOutfits();
        model.addAttribute("outfitList", outfitList);
        return "outfit/list";
    }

    @GetMapping("/add")
    public String addOutfitForm(Model model) {
        model.addAttribute("outfit", new OutfitDto());
        List<ClothingDto> clothingList = clothingService.getAllClothing();
        model.addAttribute("clothingList", clothingList);
        return "outfit/add";
    }

    @PostMapping("/add")
    public String addOutfit(@ModelAttribute OutfitDto outfitDto) {
        outfitService.saveOutfit(outfitDto);
        return "redirect:/outfit/list";
    }

    @GetMapping("/edit/{id}")
    public String editOutfitForm(@PathVariable Long id, Model model) {
        outfitService.getOutfitById(id).ifPresent(outfitDto -> model.addAttribute("outfit", outfitDto));
        List<ClothingDto> clothingList = clothingService.getAllClothing();
        model.addAttribute("clothingList", clothingList);
        return "outfit/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateOutfit(@PathVariable Long id, @ModelAttribute OutfitDto outfitDto) {
        outfitService.updateOutfit(id, outfitDto);
        return "redirect:/outfit/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteOutfit(@PathVariable Long id) {
        outfitService.deleteOutfit(id);
        return "redirect:/outfit/list";
    }
}
