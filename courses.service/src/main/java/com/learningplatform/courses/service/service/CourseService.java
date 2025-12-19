package com.learningplatform.courses.service.service;


import com.learningplatform.courses.service.dto.CourseResponseDTO;
import com.learningplatform.courses.service.mapper.CourseMapper;
import com.learningplatform.courses.service.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseService {


    private final CourseRepository courseRepository;


    public CourseResponseDTO getById(Long id){
        return courseRepository.findById(id)
                .map(CourseMapper::toDTO)
                .orElse(null);
    }

    public CourseResponseDTO getByName(String courseName){
        return courseRepository.findByCourseNameIgnoreCase(courseName)
                .map(CourseMapper::toDTO)
                .orElse(null);
    }




}
