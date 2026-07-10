package com.smartcart.controller;

import com.smartcart.repository.CategoryRepository;
import com.smartcart.repository.OrderRepository;
import com.smartcart.repository.ProductRepository;
import com.smartcart.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        List<Order> allOrders = orderRepository.findAll();

        long totalProducts = productRepository.count();
        long totalCategories = categoryRepository.count();
        long totalOrders = allOrders.size();

        double totalRevenue = allOrders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();

        long pendingOrders = allOrders.stream()
                .filter(order -> "PENDING".equals(order.getStatus()))
                .count();

        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalCategories", totalCategories);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("pendingOrders", pendingOrders);
        model.addAttribute("recentOrders", allOrders.stream().limit(5).toList());

        return "admin-dashboard";
    }
}