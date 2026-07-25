package com.example.course_platform.service;

import com.example.course_platform.entity.Teacher;
import com.example.course_platform.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    // GetTeachers
    public List<Teacher> getTeachers() {
        return teacherRepository.findAll();
    }

    // CreateTeacher
    public Teacher createTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // UpdateTeacher
    public Teacher updateTeacher(Long id, Teacher updatedTeacher) {
        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Öğretmen bulunamadı!"));

        existingTeacher.setName(updatedTeacher.getName());
        existingTeacher.setEmail(updatedTeacher.getEmail());

        return teacherRepository.save(existingTeacher);
    }

    // DeleteTeacher
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}