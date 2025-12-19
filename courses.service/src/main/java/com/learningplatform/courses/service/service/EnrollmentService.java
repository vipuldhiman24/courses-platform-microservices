package com.learningplatform.courses.service.service;


import com.learningplatform.courses.service.dto.EnrollmentResponseDTO;
import com.learningplatform.courses.service.entity.Enrollment;
import com.learningplatform.courses.service.mapper.EnrollmentMapper;
import com.learningplatform.courses.service.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private  final EnrollmentRepository repository;


    public List<EnrollmentResponseDTO>  findByStudentId(long studentId){
        return repository.findByStudentId(studentId).stream().map(EnrollmentMapper::toDTO).toList();
    }







}
