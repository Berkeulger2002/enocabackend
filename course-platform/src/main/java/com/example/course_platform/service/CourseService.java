package com.example.course_platform.service;

import com.example.course_platform.entity.Course;
import com.example.course_platform.entity.Student;
import com.example.course_platform.entity.Teacher;
import com.example.course_platform.repository.CourseRepository;
import com.example.course_platform.repository.StudentRepository;
import com.example.course_platform.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    // GetAllCoursesForTeacher
    public List<Course> getAllCoursesForTeacher(Long teacherId) {
        return courseRepository.findAllByTeacherId(teacherId);
    }

    // CreateCourseForTeacher
    public Course createCourseForTeacher(Long teacherId, Course course) {
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Öğretmen bulunamadı!"));

        course.setTeacher(teacher);

        // Yeni kurs açıldığında kontenjan kontrolü yapıp satın alınabilirliği ayarlıyoruz
        course.setPurchasable(course.getCurrentEnrolled() < course.getMaxCapacity());

        return courseRepository.save(course);
    }

    // UpdateCourseForTeacher
    public Course updateCourseForTeacher(Long courseId, Course updatedCourse) {
        Course existingCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Kurs bulunamadı!"));

        existingCourse.setName(updatedCourse.getName());
        existingCourse.setPrice(updatedCourse.getPrice());
        existingCourse.setMaxCapacity(updatedCourse.getMaxCapacity());

        // Kapasite güncellendiyse (örneğin düşürüldüyse) satın alınabilirlik durumunu tekrar kontrol et
        existingCourse.setPurchasable(existingCourse.getCurrentEnrolled() < existingCourse.getMaxCapacity());

        return courseRepository.save(existingCourse);
    }

    // DeleteCourseForTeacher
    public void deleteCourseForTeacher(Long courseId) {
        courseRepository.deleteById(courseId);
    }

    // GetCoursesForStudent
    public List<Course> getCoursesForStudent(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Öğrenci bulunamadı!"));
        return student.getEnrolledCourses();
    }
}