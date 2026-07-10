package com.smartcart.controller;

import com.smartcart.entity.User;
import com.smartcart.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register/save")
    public String registerUser(@Valid @ModelAttribute("user") User user,
                               BindingResult result, Model model) {

        if (result.hasErrors()) {
            return "register";
        }

        if (userService.isEmailExists(user.getEmail())) {
            result.rejectValue("email", "duplicate", "This email is already registered");
            return "register";
        }

        userService.registerUser(user);
        model.addAttribute("successMessage", "Registration successful! Please login.");
        return "register-success";
    }
}