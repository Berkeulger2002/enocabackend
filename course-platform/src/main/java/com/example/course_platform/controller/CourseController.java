package com.example.course_platform.controller;

import com.example.course_platform.entity.Course;
import com.example.course_platform.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // GetAllCoursesForTeacher
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<Course>> getAllCoursesForTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(courseService.getAllCoursesForTeacher(teacherId));
    }

    // CreateCourseForTeacher
    @PostMapping("/teacher/{teacherId}")
    public ResponseEntity<Course> createCourseForTeacher(@PathVariable Long teacherId, @RequestBody Course course) {
        return ResponseEntity.ok(courseService.createCourseForTeacher(teacherId, course));
    }

    // UpdateCourseForTeacher
    @PutMapping("/{courseId}")
    public ResponseEntity<Course> updateCourseForTeacher(@PathVariable Long courseId, @RequestBody Course course) {
        return ResponseEntity.ok(courseService.updateCourseForTeacher(courseId, course));
    }

    // DeleteCourseForTeacher
    @DeleteMapping("/{courseId}")
    public ResponseEntity<Void> deleteCourseForTeacher(@PathVariable Long courseId) {
        courseService.deleteCourseForTeacher(courseId);
        return ResponseEntity.ok().build();
    }

    // GetCoursesForStudent
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Course>> getCoursesForStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(courseService.getCoursesForStudent(studentId));
    }
}