package com.learningplatform.student_service.service;


import com.learningplatform.student_service.dto.StudentResponseDTO;
import com.learningplatform.student_service.mapper.StudentMapper;
import com.learningplatform.student_service.repository.StudentRepository;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    private StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public StudentResponseDTO getByEmail(String email) {
        return studentRepository.findByEmail(email)
                .map(StudentMapper::toDTO)
                .orElse(null);
    }

    public StudentResponseDTO getById(Long id) {
        return studentRepository.findById(id)
                .map(StudentMapper::toDTO)
                .orElse(null);
    }

    public StudentResponseDTO getByName(String name) {
        return studentRepository.findByNameIgnoreCase(name)
                .map(StudentMapper::toDTO)
                .orElse(null);
    }


}
