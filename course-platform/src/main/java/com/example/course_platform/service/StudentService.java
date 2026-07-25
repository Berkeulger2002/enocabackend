package com.example.course_platform.service;

import com.example.course_platform.entity.Cart;
import com.example.course_platform.entity.Student;
import com.example.course_platform.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    // AddCustomer: Yeni bir müşteri/öğrenci ekler ve ona anında boş bir sepet tanımlar
    public Student addCustomer(Student student) {
        // Öğrenciye özel yeni bir sepet oluşturuyoruz
        Cart emptyCart = new Cart();
        emptyCart.setStudent(student);

        // Sepeti öğrenciye bağlıyoruz
        student.setCart(emptyCart);

        // Veritabanına kaydediyoruz
        return studentRepository.save(student);
    }
}