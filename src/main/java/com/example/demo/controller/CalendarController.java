package com.example.demo.controller;

import com.example.demo.dto.CalendarDto;
import com.example.demo.dto.OutfitDto;
import com.example.demo.service.CalendarService;
import com.example.demo.service.OutfitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Controller
@RequestMapping("/calendar")
public class CalendarController {

    private final CalendarService calendarService;
    private final OutfitService outfitService;

    @GetMapping("/list")
    public String listCalendars(Model model) {
        List<CalendarDto> calendarList = calendarService.getAllCalendars();
        model.addAttribute("calendarList", calendarList);
        return "calendar/list";
    }

    @GetMapping("/add")
    public String addCalendarForm(Model model) {
        model.addAttribute("calendar", new CalendarDto());
        model.addAttribute("outfitList", outfitService.getAllOutfits());
        return "calendar/add";
    }

    @PostMapping("/add")
    public String addCalendar(@ModelAttribute CalendarDto calendarDto) {
        calendarService.saveCalendar(calendarDto);
        return "redirect:/calendar/list";
    }

    @GetMapping("/edit/{id}")
    public String editCalendarForm(@PathVariable Long id, Model model) {
        CalendarDto calendarDto = calendarService.getCalendarById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid calendar ID: " + id));
        model.addAttribute("calendar", calendarDto);
        model.addAttribute("outfitList", outfitService.getAllOutfits());
        return "calendar/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateCalendar(@PathVariable Long id, @ModelAttribute CalendarDto calendarDto) {
        calendarService.updateCalendar(id, calendarDto);
        return "redirect:/calendar/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteCalendar(@PathVariable Long id) {
        calendarService.deleteCalendar(id);
        return "redirect:/calendar/list";
    }
}
