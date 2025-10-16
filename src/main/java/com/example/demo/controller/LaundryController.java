package com.example.demo.controller;

import com.example.demo.dto.ClothingDto;
import com.example.demo.dto.LaundryDto;
import com.example.demo.service.ClothingService;
import com.example.demo.service.LaundryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/laundry")
public class LaundryController {

    @Autowired
    private LaundryService laundryService;

    @Autowired
    private ClothingService clothingService;

    @GetMapping("/list")
    public String listLaundry(Model model) {
        List<LaundryDto> laundryList = laundryService.getAllLaundry();
        model.addAttribute("laundryList", laundryList);
        return "laundry/list";
    }

    @GetMapping("/add")
    public String addLaundryForm(Model model) {
        model.addAttribute("laundry", new LaundryDto());
        List<ClothingDto> clothingList = clothingService.getAllClothing();
        model.addAttribute("clothingList", clothingList);
        return "laundry/add";
    }

    @PostMapping("/add")
    public String addLaundry(@ModelAttribute LaundryDto laundryDto) {
        laundryService.saveLaundry(laundryDto);
        return "redirect:/laundry/list";
    }

    @GetMapping("/edit/{id}")
    public String editLaundryForm(@PathVariable Long id, Model model) {
        laundryService.getLaundryById(id).ifPresent(laundryDto -> model.addAttribute("laundry", laundryDto));
        List<ClothingDto> clothingList = clothingService.getAllClothing();
        model.addAttribute("clothingList", clothingList);
        return "laundry/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateLaundry(@PathVariable Long id, @ModelAttribute LaundryDto laundryDto) {
        laundryService.updateLaundry(id, laundryDto);
        return "redirect:/laundry/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteLaundry(@PathVariable Long id) {
        laundryService.deleteLaundry(id);
        return "redirect:/laundry/list";
    }
}
