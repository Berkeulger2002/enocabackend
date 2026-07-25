package com.example.course_platform.controller;

import com.example.course_platform.entity.Student;
import com.example.course_platform.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // AddCustomer
    @PostMapping("/add")
    public ResponseEntity<Student> addCustomer(@RequestBody Student student) {
        return ResponseEntity.ok(studentService.addCustomer(student));
    }
}