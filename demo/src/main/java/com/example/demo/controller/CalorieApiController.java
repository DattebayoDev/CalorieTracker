package com.example.demo.controller;

import com.example.demo.entity.CalorieEntry;
import com.example.demo.repository.CalorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/calories")
public class CalorieApiController {

    @Autowired
    public CalorieRepository calorieRepository;

    @PostMapping
    public CalorieEntry saveCalorie(@RequestBody Integer request) {
        CalorieEntry entry = new CalorieEntry(request, LocalDate.now());
        return calorieRepository.save(entry);
    }

    @GetMapping("/history")
    public List<CalorieEntry> getHistory(){
        return calorieRepository.findAll();
    }

    @GetMapping("/today")
    public int getTodaysTotal() {
        List<CalorieEntry> total = calorieRepository.findByDate(LocalDate.now());
        int sum = 0;
        for (CalorieEntry entry: total) {
            sum += entry.getCalories();
        }
        return sum;
    }






}
