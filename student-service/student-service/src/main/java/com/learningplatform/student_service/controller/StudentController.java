package com.learningplatform.student_service.controller;

import com.learningplatform.student_service.dto.StudentResponseDTO;
import com.learningplatform.student_service.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // GET by email
    @GetMapping("/email/{email}")
    public ResponseEntity<StudentResponseDTO> getStudentByEmail(@PathVariable String email) {
        StudentResponseDTO dto = studentService.getByEmail(email);
        if (dto == null) {
            return ResponseEntity.notFound().build();   // 404
        }
        return ResponseEntity.ok(dto);                  // 200
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        StudentResponseDTO dto = studentService.getById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    // GET by name
    @GetMapping("/name/{name}")
    public ResponseEntity<StudentResponseDTO> getStudentByName(@PathVariable String name) {
        StudentResponseDTO dto = studentService.getByName(name);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }
}
