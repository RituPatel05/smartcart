package com.smartcart.service;

import com.smartcart.entity.Order;
import com.smartcart.entity.User;
import java.util.List;

public interface OrderService {
    Order placeOrder(User user, String fullName, String phoneNumber, String shippingAddress);
    List<Order> getOrdersByUser(Long userId);
    List<Order> getAllOrders();
    void updateOrderStatus(Long orderId, String status);
    Order getOrderById(Long orderId);
}