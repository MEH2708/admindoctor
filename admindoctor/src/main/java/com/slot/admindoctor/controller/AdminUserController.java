package com.slot.admindoctor.controller;

import com.slot.admindoctor.model.AdminUser;
import com.slot.admindoctor.service.AdminUserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")

public class AdminUserController {

    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    // Admin registration
    @PostMapping("/register")
    public AdminUser registerAdmin(@RequestBody AdminUser adminUser) {
        return adminUserService.registerAdmin(adminUser);
    }

    // View all admins
    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return adminUserService.getAllAdmins();
    }
}
