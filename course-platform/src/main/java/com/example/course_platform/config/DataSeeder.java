package com.example.course_platform.config;

import com.example.course_platform.entity.Cart;
import com.example.course_platform.entity.Course;
import com.example.course_platform.entity.Student;
import com.example.course_platform.entity.Teacher;
import com.example.course_platform.repository.CartRepository;
import com.example.course_platform.repository.CourseRepository;
import com.example.course_platform.repository.StudentRepository;
import com.example.course_platform.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final CartRepository cartRepository;

    @Override
    public void run(String... args) throws Exception {
        // Eğer veritabanında hiç öğretmen yoksa, sahte verileri yükle
        if (teacherRepository.count() == 0) {

            // 1. Öğretmenleri Oluştur
            Teacher teacher1 = new Teacher();
            teacher1.setName("Engin Demiroğ");
            teacher1.setEmail("engin@example.com");
            teacherRepository.save(teacher1);

            Teacher teacher2 = new Teacher();
            teacher2.setName("Atıl Samancıoğlu");
            teacher2.setEmail("atil@example.com");
            teacherRepository.save(teacher2);

            // 2. Öğrencileri ve Sepetlerini Oluştur
            Student student1 = new Student();
            student1.setName("Osman Berke Ülger");
            student1.setEmail("osmanberke@example.com");
            studentRepository.save(student1);

            Cart cart1 = new Cart();
            cart1.setStudent(student1);
            cartRepository.save(cart1); // Osman Berke'ye sepet bağlandı

            Student student2 = new Student();
            student2.setName("Ayşe Yılmaz");
            student2.setEmail("ayse@example.com");
            studentRepository.save(student2);

            Cart cart2 = new Cart();
            cart2.setStudent(student2);
            cartRepository.save(cart2); // Ayşe'ye sepet bağlandı

            // 3. Kursları Oluştur
            Course course1 = new Course();
            course1.setName("Java ve Spring Boot Geliştirici Kampı");
            course1.setPrice(new BigDecimal("1250.00"));
            course1.setMaxCapacity(50);
            course1.setPurchasable(true);
            course1.setCurrentEnrolled(0);
            course1.setTeacher(teacher1);
            courseRepository.save(course1);

            Course course2 = new Course();
            course2.setName("Kotlin ile Android Geliştirme");
            course2.setPrice(new BigDecimal("900.00"));
            course2.setMaxCapacity(30);
            course2.setPurchasable(true);
            course2.setCurrentEnrolled(0);
            course2.setTeacher(teacher2);
            courseRepository.save(course2);

            Course course3 = new Course();
            course3.setName("C# ve .NET Core Mimari Tasarım");
            course3.setPrice(new BigDecimal("1500.00"));
            course3.setMaxCapacity(20);
            course3.setPurchasable(true);
            course3.setCurrentEnrolled(0);
            course3.setTeacher(teacher1); // Engin Hoca'nın 2. kursu
            courseRepository.save(course3);

            System.out.println("Sahte (Mock) veriler veritabanına başarıyla yüklendi!");
        }
    }
}