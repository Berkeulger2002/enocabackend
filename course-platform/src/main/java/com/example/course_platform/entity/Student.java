package com.example.course_platform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
public class Student extends BaseEntity {

    private String name;
    private String email;

    // Her öğrencinin tek bir sepeti olur (One-to-One)
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private Cart cart;

    // Bir öğrencinin birden fazla siparişi olabilir (One-to-Many)
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Order> orders;

    // Bir öğrenci birden fazla kursa katılabilir (Many-to-Many)
    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> enrolledCourses;
}