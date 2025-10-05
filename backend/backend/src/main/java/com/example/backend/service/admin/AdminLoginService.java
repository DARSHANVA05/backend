package com.example.backend.service.admin;

import com.example.backend.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminLoginService {

    @Autowired
    private AdminRepository adminRepository;

    public boolean validateLogin(String username, String password) {
        return adminRepository.findByUserNameAndPassword(username, password).isPresent();
    }
}
