package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonGetter;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDate;

@Data
@Entity
public class CalorieEntry {
    @Id
    @GeneratedValue
    private Long id;
    private int calories;
    private LocalDate date;

    public CalorieEntry(Integer request, LocalDate now) {
    }

    public CalorieEntry(){};
}
