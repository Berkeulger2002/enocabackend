package com.example.course_platform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "orders") // Veritabanında "order" özel bir kelime olduğu için "orders" yapıyoruz
@Getter
@Setter
@NoArgsConstructor
public class Order extends BaseEntity {

    // Siparişe özel üretilecek benzersiz kod (Örn: ORD-10293)
    private String orderCode;

    // Bu siparişi kim verdi?
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // Siparişin toplam tutarı
    private BigDecimal totalPrice;
}