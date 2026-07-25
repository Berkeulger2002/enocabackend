package com.example.course_platform.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
@NoArgsConstructor
public class CartItem extends BaseEntity {

    // Bu eleman hangi sepete ait?
    @ManyToOne
    @JoinColumn(name = "cart_id")
    @JsonIgnore
    private Cart cart;

    // Bu eleman hangi kursu temsil ediyor?
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // Sepete eklendiği andaki fiyat (Sonradan kursun fiyatı değişirse sepet etkilenmesin diye)
    private BigDecimal priceAtAddition;
}