package com.learningplatform.student_service.dto;


import com.learningplatform.student_service.entity.Gender;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentResponseDTO {


    private Long studentId;
    private String name;
    private String email;
    private Integer age;
    private Gender gender;
    private String phoneNumber;

}
