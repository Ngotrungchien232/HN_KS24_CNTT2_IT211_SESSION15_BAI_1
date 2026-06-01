package com.session15_bai1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    public String home() {
        return "Chao mung den SmartRetail Hub";
    }

    @GetMapping("/public/products")
    public String getPublicProducts() {
        return "Danh sach san pham cong khai";
    }

    @GetMapping("/admin/orders")
    public String getOrders() {
        return "Danh sach don hang - Chi danh cho ADMIN";
    }

    @GetMapping("/user/profile")
    public String userProfile() {
        return "Trang ca nhan nguoi dung";
    }
}
