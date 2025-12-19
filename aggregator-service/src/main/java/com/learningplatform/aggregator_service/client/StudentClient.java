package com.learningplatform.aggregator_service.client;


import com.learningplatform.aggregator_service.dto.StudentResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "student-service")
public interface StudentClient {
    @GetMapping("/students/name/{name}")
    StudentResponseDTO getByName(@PathVariable("name") String name);

    @GetMapping("/students/{id}")
    StudentResponseDTO getStudentById(@PathVariable("id") Long id);

}
// so basically we make an interface and tell it to use the url that we have provided an the method signatures
// of the methods we want to be using from these services