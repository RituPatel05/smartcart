package com.smartcart.controller;

import com.smartcart.entity.Order;
import com.smartcart.security.CustomUserDetails;
import com.smartcart.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/checkout")
    public String showCheckout() {
        return "checkout";
    }

    @PostMapping("/checkout/place")
    public String placeOrder(@AuthenticationPrincipal CustomUserDetails userDetails,
                             @RequestParam("fullName") String fullName,
                             @RequestParam("phoneNumber") String phoneNumber,
                             @RequestParam("shippingAddress") String shippingAddress,
                             Model model) {
        Order order = orderService.placeOrder(userDetails.getUser(), fullName, phoneNumber, shippingAddress);
        model.addAttribute("order", order);
        return "order-success";
    }

    @GetMapping("/my-orders")
    public String myOrders(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        model.addAttribute("orders", orderService.getOrdersByUser(userDetails.getUser().getId()));
        return "my-orders";
    }

    @GetMapping("/admin/orders")
    public String allOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "admin-orders";
    }

    @GetMapping("/admin/orders/view/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.getOrderById(id));
        return "order-detail";
    }

    @PostMapping("/admin/orders/update-status")
    public String updateStatus(@RequestParam("orderId") Long orderId,
                               @RequestParam("status") String status) {
        orderService.updateOrderStatus(orderId, status);
        return "redirect:/admin/orders";
    }
}