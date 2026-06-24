package com.surya.oms.service;

import com.surya.oms.dto.OrderRequest;
import com.surya.oms.dto.OrderResponse;
import com.surya.oms.entity.Order;

import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(OrderRequest request, String userEmail);
    OrderResponse getOrderById(Long id);
    List<OrderResponse> getMyOrders(String userEmail);
    List<OrderResponse> getAllOrders();
    OrderResponse updateOrderStatus(Long id, Order.OrderStatus status);
    OrderResponse cancelOrder(Long id, String userEmail);
}
