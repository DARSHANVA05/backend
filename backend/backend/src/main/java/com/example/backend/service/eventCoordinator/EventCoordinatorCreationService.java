package com.example.backend.service.eventCoordinator;

import com.example.backend.model.Admin;
import com.example.backend.model.EventCoordinator;
import com.example.backend.repository.AdminRepository;
import com.example.backend.repository.EventCoordinatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.logging.Logger;

@Service
public class EventCoordinatorCreationService {

    @Autowired
    private EventCoordinatorRepository coordinatorRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private OtpServiceForEventCoordinator otpService;

    // Stores pending coordinator registrations keyed by phone number
    private final Map<String, EventCoordinator> pendingRegistrations = new HashMap<>();

    private static final Logger logger = Logger.getLogger(EventCoordinatorCreationService.class.getName());



    /**
     * Step 1 — Add Event Coordinator (Generate OTP and send it)
     */
    public String addEventCoordinator(EventCoordinator coordinator) {
        try {
            Optional<Admin> adminOpt = adminRepository.findById(coordinator.getAdmin().getAdminId());
            if (adminOpt.isEmpty()) {
                throw new RuntimeException("Admin not found with id: " + coordinator.getAdmin().getAdminId());
            }

            // Validation checks
            if (coordinatorRepository.findByUserName(coordinator.getUserName()).isPresent()) {
                throw new RuntimeException("Username '" + coordinator.getUserName() + "' already exists");
            }
            if (coordinatorRepository.findByEmail(coordinator.getEmail()).isPresent()) {
                throw new RuntimeException("Email '" + coordinator.getEmail() + "' already exists");
            }
            if (coordinatorRepository.findByAadharNo(coordinator.getAadharNo()).isPresent()) {
                throw new RuntimeException("Aadhar number '" + coordinator.getAadharNo() + "' already exists");
            }
            if (coordinatorRepository.findByPhno(coordinator.getPhno()).isPresent()) {
                throw new RuntimeException("Phone number '" + coordinator.getPhno() + "' already exists");
            }
            logger.info("validation done");
            // Generate OTP
            String otp = String.format("%06d", new Random().nextInt(999999));
            coordinator.setOtp(otp);

            logger.info("coordinator.getPhno()"+coordinator.getPhno());
            // Store temporarily keyed by phone number
            pendingRegistrations.put(coordinator.getPhno(), coordinator);

            // Send OTP to coordinator’s phone number
            boolean otpSent = otpService.sendOtpAccountCreation(coordinator.getPhno(), otp, coordinator.getName());
            if (!otpSent) {
                logger.info("coordinator.getPhno()"+coordinator.getPhno());
                throw new RuntimeException("Failed to send OTP to " + coordinator.getPhno());
            }

            return "OTP sent successfully to " + coordinator.getPhno();

        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Database constraint violation: " + e.getRootCause().getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Error while creating coordinator: " + e.getMessage());
        }
    }

    /**
     * Step 2 — Verify OTP and save coordinator
     */
    public EventCoordinator verifyOtp(String phno, String otp) {
        System.out.println(phno+" : "+otp);
        EventCoordinator coordinator = pendingRegistrations.get(phno);

        if (coordinator == null) {
            throw new RuntimeException("No pending registration found for this phone number");
        }

        if (!coordinator.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        // Assign admin
        coordinator.setAdmin(adminRepository.findById(coordinator.getAdmin().getAdminId()).orElseThrow(
                () -> new RuntimeException("Admin not found for id: " + coordinator.getAdmin().getAdminId())
        ));

        // Save permanently
        EventCoordinator savedCoordinator = coordinatorRepository.save(coordinator);

        // Remove from temporary list
        pendingRegistrations.remove(phno);

        return savedCoordinator;
    }
}
