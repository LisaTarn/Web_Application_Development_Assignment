package com.example.Assignment0.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required.")
    @Size(max = 100, message = "Title must be at most 100 characters.")
    private String title;

    @NotBlank(message = "Category is required.")
    private String category;

    @NotBlank(message = "Level is required.")
    private String level;

    @Min(value = 1, message = "Duration must be at least 1 hour.")
    @Max(value = 200, message = "Duration must be at most 200 hours.")
    private int durationHours;

    @NotBlank(message = "Instructor name is required.")
    private String instructorName;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
