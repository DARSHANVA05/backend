package com.example.backend.controller.login;

import com.example.backend.dto.login.LoginRequest;
import com.example.backend.dto.login.LoginResponse;

import com.example.backend.service.eventCoordinator.EventCoordinatorLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/event-coordinator")
public class EventCoordinatorLoginController {

    @Autowired
    private EventCoordinatorLoginService eventCoordinatorLoginService;

    @CrossOrigin(origins = "*")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        boolean success = eventCoordinatorLoginService.validateLogin(request.getUsername(), request.getPassword());

        if (success) {
            return ResponseEntity.ok(new LoginResponse("success", "Event Coordinator login successful"));
        } else {
            return ResponseEntity.badRequest()
                    .body(new LoginResponse("error", "Invalid event coordinator credentials"));
        }
    }
}
