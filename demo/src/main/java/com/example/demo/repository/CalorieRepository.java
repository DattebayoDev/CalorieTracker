package com.example.demo.repository;

import com.example.demo.entity.CalorieEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CalorieRepository extends JpaRepository<CalorieEntry, Long> {
    List<CalorieEntry> findByDate(LocalDate date);
}
