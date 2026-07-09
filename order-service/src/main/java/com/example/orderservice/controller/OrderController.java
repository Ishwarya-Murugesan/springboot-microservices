package com.example.orderservice.controller;

import com.example.orderservice.entity.OrderDetails;
import com.example.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;
import com.example.orderservice.dto.OrderResponse;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderDetails save(@RequestBody OrderDetails order) {
        return service.save(order);
    }

    @GetMapping
    public List<OrderDetails> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public OrderDetails getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @GetMapping("/details/{id}")
    public OrderResponse getOrderWithProduct(@PathVariable Long id) {
        return service.getOrderWithProduct(id);
    }
}