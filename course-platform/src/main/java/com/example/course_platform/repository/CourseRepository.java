package com.example.course_platform.repository;

import com.example.course_platform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Belirli bir öğretmene ait olan kursları getirmemizi sağlayacak özel metodumuz
    List<Course> findAllByTeacherId(Long teacherId);
}