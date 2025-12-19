package com.learningplatform.aggregator_service.controller;
import com.learningplatform.aggregator_service.dto.StudentSummaryDTO;
import com.learningplatform.aggregator_service.service.AggregatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/aggregator")
@RequiredArgsConstructor
public class AggregatorController {

    private final AggregatorService aggregatorService;

    // SEARCH BY NAME → RequestParam
    @GetMapping("/student")
    public ResponseEntity<StudentSummaryDTO> getStudentSummaryByName(@RequestParam String name) {
        StudentSummaryDTO summary = aggregatorService.getStudentSummaryByName(name);
        if (summary == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(summary);
    }

    // GET BY ID → PathVariable
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentSummaryDTO> getStudentSummaryById(@PathVariable Long id) {
        StudentSummaryDTO summary = aggregatorService.getStudentSummaryById(id);
        if (summary == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(summary);
    }
}