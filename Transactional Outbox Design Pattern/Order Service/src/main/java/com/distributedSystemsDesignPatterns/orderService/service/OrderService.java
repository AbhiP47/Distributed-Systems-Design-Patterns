package com.distributedSystemsDesignPatterns.orderService.service;

import com.distributedSystemsDesignPatterns.orderService.dto.OrderRequestDTO;
import com.distributedSystemsDesignPatterns.orderService.entity.Order;
import com.distributedSystemsDesignPatterns.orderService.entity.Outbox;
import com.distributedSystemsDesignPatterns.orderService.mapper.OrderDTOtoEntityMapper;
import com.distributedSystemsDesignPatterns.orderService.mapper.OrderEntityToOutboxEntityMapper;
import com.distributedSystemsDesignPatterns.orderService.repository.OrderRepository;
import com.distributedSystemsDesignPatterns.orderService.repository.OutboxRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderDTOtoEntityMapper orderDTOtoEntityMapper;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OutboxRepository outboxRepository;

    @Autowired
    private OrderEntityToOutboxEntityMapper orderEntityToOutboxEntityMapper;


    @Transactional
    public Order createOrder(OrderRequestDTO orderRequestDTO) {

        Order order = orderDTOtoEntityMapper.map(orderRequestDTO);
        order = orderRepository.save(order);

        Outbox outbox = orderEntityToOutboxEntityMapper.map(order);
        outboxRepository.save(outbox);

        return order;
    }
}