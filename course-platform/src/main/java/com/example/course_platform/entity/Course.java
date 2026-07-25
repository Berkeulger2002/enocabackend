package com.example.course_platform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
public class Course extends BaseEntity {

    private String name;

    // Kursun fiyatı
    private BigDecimal price;

    // Kursun kabul edebileceği maksimum öğrenci sayısı
    private int maxCapacity;

    // Şu an kursa kayıtlı olan aktif öğrenci sayısı
    private int currentEnrolled = 0;

    // Kurs sepete eklenebilir durumda mı? (Kontenjan dolunca false yapacağız)
    private boolean isPurchasable = true;

    // Her kurs bir öğretmene aittir (Many-to-One)
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    // Bu kursa kayıtlı olan öğrenciler (Many-to-Many - Student tablosundan beslenir)
    @ManyToMany(mappedBy = "enrolledCourses")
    private List<Student> students;
}