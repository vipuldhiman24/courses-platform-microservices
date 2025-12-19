package com.learningplatform.courses.service.entity;


import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;


@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Course {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cousrseID;

    private String courseName;

    private String category; // e.g., Language, STEM, Coding

    private String description;

    @Enumerated(EnumType.STRING)
    private Level level; // Beginner, Intermediate, Advanced

    private Integer durationHours;

    private Boolean active; // true/false


}
