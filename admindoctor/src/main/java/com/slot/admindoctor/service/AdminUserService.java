package com.slot.admindoctor.service;

import com.slot.admindoctor.model.AdminUser;
import com.slot.admindoctor.repository.AdminUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminUserService {

    private final AdminUserRepository adminUserRepository;

    public AdminUserService(AdminUserRepository adminUserRepository) {
        this.adminUserRepository = adminUserRepository;
    }

    public AdminUser registerAdmin(AdminUser adminUser) {
        return adminUserRepository.save(adminUser);
    }

    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }

    public AdminUser getAdminById(String adminId) {
        return adminUserRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }
}
