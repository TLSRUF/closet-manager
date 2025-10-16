package com.example.demo.service;

import com.example.demo.entity.Calendar;
import com.example.demo.entity.Outfit;
import com.example.demo.entity.User;
import com.example.demo.repository.CalendarRepository;
import com.example.demo.repository.OutfitRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.dto.CalendarDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CalendarService {

    @Autowired
    private CalendarRepository calendarRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OutfitRepository outfitRepository;

    public CalendarDto saveCalendar(CalendarDto calendarDto) {
        Calendar calendar = new Calendar();
        calendar.setDate(calendarDto.getDate());

        if (calendarDto.getUserId() != null) {
            userRepository.findById(calendarDto.getUserId()).ifPresent(calendar::setUser);
        }
        if (calendarDto.getOutfitId() != null) {
            outfitRepository.findById(calendarDto.getOutfitId()).ifPresent(calendar::setOutfit);
        }

        Calendar savedCalendar = calendarRepository.save(calendar);
        calendarDto.setId(savedCalendar.getId());
        return calendarDto;
    }

    public List<CalendarDto> getAllCalendars() {
        return calendarRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public Optional<CalendarDto> getCalendarById(Long id) {
        return calendarRepository.findById(id).map(this::convertToDto);
    }

    public CalendarDto updateCalendar(Long id, CalendarDto calendarDto) {
        return calendarRepository.findById(id).map(calendar -> {
            calendar.setDate(calendarDto.getDate());
            if (calendarDto.getUserId() != null) {
                userRepository.findById(calendarDto.getUserId()).ifPresent(calendar::setUser);
            }
            if (calendarDto.getOutfitId() != null) {
                outfitRepository.findById(calendarDto.getOutfitId()).ifPresent(calendar::setOutfit);
            }
            Calendar updatedCalendar = calendarRepository.save(calendar);
            return convertToDto(updatedCalendar);
        }).orElse(null);
    }

    public void deleteCalendar(Long id) {
        calendarRepository.deleteById(id);
    }

    private CalendarDto convertToDto(Calendar calendar) {
        CalendarDto dto = new CalendarDto();
        dto.setId(calendar.getId());
        dto.setDate(calendar.getDate());
        if (calendar.getUser() != null) {
            dto.setUserId(calendar.getUser().getId());
        }
        if (calendar.getOutfit() != null) {
            dto.setOutfitId(calendar.getOutfit().getId());
        }
        return dto;
    }
}
