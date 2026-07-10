package com.smartcart.controller;

import com.smartcart.security.CustomUserDetails;
import com.smartcart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProfileController {

    @Autowired
    private UserService userService;

    @GetMapping("/profile")
    public String showProfile(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        model.addAttribute("user", userDetails.getUser());
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@AuthenticationPrincipal CustomUserDetails userDetails,
                                @RequestParam("fullName") String fullName,
                                Model model) {
        userService.updateProfile(userDetails.getUser().getId(), fullName);
        model.addAttribute("user", userDetails.getUser());
        model.addAttribute("successMessage", "Profile updated successfully");
        return "profile";
    }

    @PostMapping("/profile/change-password")
    public String changePassword(@AuthenticationPrincipal CustomUserDetails userDetails,
                                 @RequestParam("oldPassword") String oldPassword,
                                 @RequestParam("newPassword") String newPassword,
                                 Model model) {
        boolean success = userService.changePassword(userDetails.getUser().getId(), oldPassword, newPassword);
        model.addAttribute("user", userDetails.getUser());

        if (success) {
            model.addAttribute("successMessage", "Password changed successfully");
        } else {
            model.addAttribute("errorMessage", "Old password is incorrect");
        }
        return "profile";
    }
}