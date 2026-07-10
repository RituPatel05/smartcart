package com.smartcart.service;

import com.smartcart.entity.User;

public interface UserService {
    User registerUser(User user);
    boolean isEmailExists(String email);
    void updateProfile(Long userId, String fullName);
    boolean changePassword(Long userId, String oldPassword, String newPassword);
}