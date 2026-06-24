package com.surya.oms.dto;

import com.surya.oms.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String customerEmail;
    private List<OrderItemResponse> items;
    private Order.OrderStatus status;
    private Double totalAmount;
    private LocalDateTime createdAt;
}
