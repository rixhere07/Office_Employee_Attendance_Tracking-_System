package com.examly.springapp.service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminUserServiceImpl implements AdminUserService {
    @Autowired
    private AdminUserRepository adminUserRepository;

    @Override
    public AdminUser save(AdminUser adminUser) {
        return adminUserRepository.save(adminUser);
    }

    @Override
    public AdminUser findById(Long id) {
        return adminUserRepository.findById(id).orElse(null);
    }

    @Override
    public AdminUser update(Long id, AdminUser adminUser) {
        adminUser.setId(id);
        return adminUserRepository.save(adminUser);
    }

    @Override
    public List<AdminUser> findAll() {
        return adminUserRepository.findAll();
    }
}