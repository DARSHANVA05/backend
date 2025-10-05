package com.example.backend.controller.login;

import com.example.backend.dto.login.LoginRequest;
import com.example.backend.dto.login.LoginResponse;
import com.example.backend.service.admin.AdminLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminLoginController {

    @Autowired
    private AdminLoginService adminLoginService;

    @CrossOrigin(origins = "*")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        boolean success = adminLoginService.validateLogin(request.getUsername(), request.getPassword());

        if (success) {
            return ResponseEntity.ok(new LoginResponse("success", "Admin login successful"));
        } else {
            return ResponseEntity.badRequest()
                    .body(new LoginResponse("error", "Invalid admin credentials"));
        }
    }
}
