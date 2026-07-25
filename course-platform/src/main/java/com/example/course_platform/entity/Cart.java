package com.example.course_platform.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor
public class Cart extends BaseEntity {

    // Bu sepet hangi öğrenciye/müşteriye ait?
    @OneToOne
    @JoinColumn(name = "student_id")
    @JsonIgnore
    private Student student;

    // Sepetin içindeki kurslar (CartItem listesi)
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    // Sepetin anlık toplam tutarı
    private BigDecimal totalPrice = BigDecimal.ZERO;
}