package com.distributedSystemsDesignPatterns.transactionalOutboxPattern.controller;


import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.dto.OrderRequestDTO;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.entity.Order;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequestDTO orderRequest) {
        Order createdOrder = orderService.createOrder(orderRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }
}