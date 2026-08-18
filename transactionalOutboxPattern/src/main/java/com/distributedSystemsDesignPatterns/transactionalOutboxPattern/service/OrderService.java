package com.distributedSystemsDesignPatterns.transactionalOutboxPattern.service;

import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.dto.OrderRequestDTO;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.entity.Order;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.entity.Outbox;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.mapper.OrderDTOtoEntityMapper;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.mapper.OrderEntityToOutboxEntityMapper;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.repository.OrderRepository;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.repository.OutboxRepository;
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