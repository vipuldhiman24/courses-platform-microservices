package com.learningplatform.student_service.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private long studentId;

    private String name;

    @Column(nullable = false , unique = true)
    private String email;

    @Column(nullable = false , unique = true)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(nullable = false)
    private Integer age;

}
