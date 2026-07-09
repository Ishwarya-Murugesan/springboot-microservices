package com.example.orderservice.service;

import com.example.orderservice.entity.OrderDetails;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.web.client.RestTemplate;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.Product;


@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public OrderDetails save(OrderDetails order) {
        return repository.save(order);
    }

    public List<OrderDetails> getAll() {
        return repository.findAll();
    }

    public OrderDetails getById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public OrderResponse getOrderWithProduct(Long id) {

        OrderDetails order = repository.findById(id).orElse(null);

        if (order == null) {
            return null;
        }

        Product product = restTemplate.getForObject(
                "http://localhost:8081/products/" + order.getProductId(),
                Product.class);

        double totalPrice = product.getPrice() * order.getQuantity();

        return new OrderResponse(
                order.getId(),
                product.getName(),
                product.getPrice(),
                order.getQuantity(),
                totalPrice
        );
    }
}