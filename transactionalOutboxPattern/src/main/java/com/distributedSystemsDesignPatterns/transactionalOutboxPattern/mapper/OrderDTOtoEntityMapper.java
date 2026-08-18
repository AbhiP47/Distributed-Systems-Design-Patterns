package com.distributedSystemsDesignPatterns.transactionalOutboxPattern.mapper;

import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.dto.OrderRequestDTO;
import com.distributedSystemsDesignPatterns.transactionalOutboxPattern.entity.Order;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.time.LocalDate;


@Component
public class OrderDTOtoEntityMapper {


    public Order map(OrderRequestDTO orderRequestDTO) {
        return
                Order.builder()
                        .customerId(orderRequestDTO.getCustomerId())
                        .name(orderRequestDTO.getName())
                        .productType(orderRequestDTO.getProductType())
                        .quantity(orderRequestDTO.getQuantity())
                        .price(orderRequestDTO.getPrice())
                        .orderDate(Date.valueOf(LocalDate.EPOCH))
                        .build();
    }
}