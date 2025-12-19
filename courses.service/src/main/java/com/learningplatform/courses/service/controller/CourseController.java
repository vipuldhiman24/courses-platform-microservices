package com.learningplatform.courses.service.controller;


import com.learningplatform.courses.service.dto.CourseResponseDTO;
import com.learningplatform.courses.service.entity.Course;
import com.learningplatform.courses.service.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private  final CourseService courseService;

    @GetMapping("/id/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseByID(@PathVariable Long id){
        CourseResponseDTO dto = courseService.getById(id);
        if(dto == null ) { return ResponseEntity.notFound().build(); }
        return  ResponseEntity.ok(dto);
    }


    @GetMapping("/coursename/{name}")
    public ResponseEntity<CourseResponseDTO> getCourseByName(@PathVariable String name){
        CourseResponseDTO dto = courseService.getByName(name);
        if(dto == null ) { return  ResponseEntity.notFound().build();}
        return  ResponseEntity.ok(dto);
    }


}
