package com.learningplatform.courses.service.controller;


import com.learningplatform.courses.service.dto.EnrollmentResponseDTO;
import com.learningplatform.courses.service.service.EnrollmentService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor


public class EnrollmentController {

    private final EnrollmentService enrollmentService;


    @GetMapping("/{id}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getByStudnetId(@PathVariable Long id){


        List<EnrollmentResponseDTO> list = enrollmentService.findByStudentId(id) ;
        if(list.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(list);


    }
}
