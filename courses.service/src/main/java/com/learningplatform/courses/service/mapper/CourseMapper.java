package com.learningplatform.courses.service.mapper;


import com.learningplatform.courses.service.dto.CourseResponseDTO;
import com.learningplatform.courses.service.entity.Course;

public class CourseMapper {

    public static CourseResponseDTO toDTO(Course course){

        if(course == null) return null;

        return CourseResponseDTO.builder()
                .cousrseID(course.getCousrseID())
                .courseName(course.getCourseName())
                .description(course.getDescription())
                .level(course.getLevel())
                .category(course.getCategory())
                .durationHours(course.getDurationHours())
                .active(course.getActive())
                .build();
    }

    public static Course toEntity(CourseResponseDTO dto){
        if(dto == null) return null;

        return Course.builder()
                .cousrseID(dto.getCousrseID())
                .courseName(dto.getCourseName())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .durationHours(dto.getDurationHours())
                .active(dto.getActive())
                .level(dto.getLevel())
                .build();


    }
}
