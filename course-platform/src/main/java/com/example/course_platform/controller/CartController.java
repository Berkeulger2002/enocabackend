package com.example.course_platform.controller;

import com.example.course_platform.entity.Cart;
import com.example.course_platform.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // GetCart
    @GetMapping("/student/{studentId}")
    public ResponseEntity<Cart> getCart(@PathVariable Long studentId) {
        return ResponseEntity.ok(cartService.getCart(studentId));
    }

    // AddCourseToCart
    @PostMapping("/student/{studentId}/add-course/{courseId}")
    public ResponseEntity<Cart> addCourseToCart(@PathVariable Long studentId, @PathVariable Long courseId) {
        return ResponseEntity.ok(cartService.addCourseToCart(studentId, courseId));
    }

    // RemoveCourseFromCart
    @DeleteMapping("/student/{studentId}/remove-item/{cartItemId}")
    public ResponseEntity<Cart> removeCourseFromCart(@PathVariable Long studentId, @PathVariable Long cartItemId) {
        return ResponseEntity.ok(cartService.removeCourseFromCart(studentId, cartItemId));
    }

    // EmptyCart
    @DeleteMapping("/student/{studentId}/empty")
    public ResponseEntity<Cart> emptyCart(@PathVariable Long studentId) {
        return ResponseEntity.ok(cartService.emptyCart(studentId));
    }
}