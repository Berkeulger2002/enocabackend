package com.example.course_platform.controller;

import com.example.course_platform.entity.Order;
import com.example.course_platform.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // PlaceOrder (Siparişi Tamamla)
    @PostMapping("/student/{studentId}/place")
    public ResponseEntity<Order> placeOrder(@PathVariable Long studentId) {
        return ResponseEntity.ok(orderService.placeOrder(studentId));
    }

    // GetOrderForCode
    @GetMapping("/code/{orderCode}")
    public ResponseEntity<Order> getOrderForCode(@PathVariable String orderCode) {
        return ResponseEntity.ok(orderService.getOrderForCode(orderCode));
    }

    // GetAllOrdersForCustomer
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Order>> getAllOrdersForCustomer(@PathVariable Long studentId) {
        return ResponseEntity.ok(orderService.getAllOrdersForCustomer(studentId));
    }
}