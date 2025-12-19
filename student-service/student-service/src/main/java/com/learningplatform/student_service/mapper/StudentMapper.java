package com.learningplatform.student_service.mapper;

import com.learningplatform.student_service.dto.StudentResponseDTO;
import com.learningplatform.student_service.entity.Student;

public class StudentMapper {

    public static StudentResponseDTO toDTO(Student student) {
        if (student == null) return null;

        return StudentResponseDTO.builder()
                .studentId(student.getStudentId())
                .name(student.getName())
                .email(student.getEmail())
                .age(student.getAge())
                .gender(student.getGender())
                .phoneNumber(student.getPhoneNumber())
                .build();
    }

    public static Student toEntity(StudentResponseDTO dto) {
        if (dto == null) return null;

        return Student.builder()
                .studentId(dto.getStudentId())
                .name(dto.getName())
                .email(dto.getEmail())
                .age(dto.getAge())
                .gender(dto.getGender())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }
}
