package com.example.backend.controller.eventCoordinator;

import com.example.backend.dto.eventCoordinator.EventCoordinatorCreationRequest;
import com.example.backend.dto.eventCoordinator.EventCoordinatorCreationResponse;
import com.example.backend.dto.eventCoordinator.OtpVerificationRequest;
import com.example.backend.model.Admin;
import com.example.backend.model.EventCoordinator;
import com.example.backend.repository.AdminRepository;
import com.example.backend.service.eventCoordinator.EventCoordinatorCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/event-coordinator")
public class EventCoordinatorCreationController {

    @Autowired
    private EventCoordinatorCreationService coordinatorService;

    @Autowired
    private AdminRepository adminRepository;

    @CrossOrigin(origins = "*")
    @PostMapping("/register")
    public ResponseEntity<EventCoordinatorCreationResponse> requestOtp(@RequestBody EventCoordinatorCreationRequest request) {
        try {
            EventCoordinator coordinator = new EventCoordinator();
            coordinator.setName(request.getName());
            coordinator.setUserName("ec"+request.getUserName());
            coordinator.setPassword(request.getPassword());
            coordinator.setEmail(request.getEmail());
            coordinator.setPhno(request.getPhno());
            coordinator.setAddress(request.getAddress());
            coordinator.setAadharNo(request.getAadharNo());
            coordinator.setAge(request.getAge());
            coordinator.setYearsOfService(request.getYearsOfService());
            coordinator.setPhno(request.getPhno());
            Admin admin = adminRepository.findById(request.getAdminId())
                    .orElseThrow(() -> new RuntimeException("Admin not found with id: " + request.getAdminId()));
            coordinator.setAdmin(admin);

            String message = coordinatorService.addEventCoordinator(coordinator);

            return ResponseEntity.ok(new EventCoordinatorCreationResponse("success", Map.of("message", message)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new EventCoordinatorCreationResponse("error", e.getMessage()));
        }
    }

    @CrossOrigin(origins = "*")
    @PostMapping("/verify-otp")
    public ResponseEntity<EventCoordinatorCreationResponse> verifyOtp(@RequestBody OtpVerificationRequest request) {
        try {
            EventCoordinator savedCoordinator = coordinatorService.verifyOtp(request.getPhno(), request.getOtp());

            Map<String, Object> data = new HashMap<>();
            data.put("coordinatorId", savedCoordinator.getCoordinatorId());
            data.put("name", savedCoordinator.getName());
            data.put("email", savedCoordinator.getEmail());
            data.put("userName", savedCoordinator.getUserName());

            return ResponseEntity.ok(new EventCoordinatorCreationResponse("success", data));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new EventCoordinatorCreationResponse("error", e.getMessage()));
        }
    }

}
