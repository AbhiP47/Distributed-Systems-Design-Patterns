package com.distributedSystemsDesignPatterns.orderService.mapper;

import com.distributedSystemsDesignPatterns.orderService.dto.OrderRequestDTO;
import com.distributedSystemsDesignPatterns.orderService.entity.Order;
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