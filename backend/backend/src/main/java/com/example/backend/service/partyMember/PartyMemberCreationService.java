package com.example.backend.service.partyMember;

import com.example.backend.model.EventCoordinator;
import com.example.backend.model.PartyMember;
import com.example.backend.repository.EventCoordinatorRepository;
import com.example.backend.repository.PartyMemberRepository;
import com.example.backend.service.partyMember.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class PartyMemberCreationService {

    @Autowired
    private PartyMemberRepository memberRepository;

    @Autowired
    private OtpService otpService;


    private final Map<String, PartyMember> pendingRegistrations = new HashMap<>();

    @Autowired
    private EventCoordinatorRepository eventCoordinatorRepository;


    public String addMember(PartyMember member) {
        try {
            // Validation
            if (memberRepository.findByUserName(member.getUserName()).isPresent()) {
                throw new RuntimeException("Username '" + member.getUserName() + "' already exists");
            }
            if (memberRepository.findByEmail(member.getEmail()).isPresent()) {
                throw new RuntimeException("Email '" + member.getEmail() + "' already exists");
            }
            if (memberRepository.findByAadharno(member.getAadharno()).isPresent()) {
                throw new RuntimeException("Aadhar number '" + member.getAadharno() + "' already exists");
            }
            if (memberRepository.findByPhno(member.getPhno()).isPresent()) {
                throw new RuntimeException("Phone number '" + member.getPhno() + "' already exists");
            }

            // Generate OTP
            String otp = String.format("%06d", new Random().nextInt(999999));
            member.setOtp(otp);

            // Store temporarily
            pendingRegistrations.put(member.getPhno(), member);

            // Send OTP
            boolean otpSent = otpService.sendOtpAccountCreation(member.getPhno(), otp, member.getName());
            if (!otpSent) {
                throw new RuntimeException("Failed to send OTP to " + member.getPhno());
            }

            return otp;

        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Database constraint violation: " + e.getRootCause().getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Error while adding member: " + e.getMessage());
        }
    }


    public PartyMember verifyOtp(String phno, String otp) {
        PartyMember member = pendingRegistrations.get(phno);

        if (member == null) {
            throw new RuntimeException("No pending registration found for this phone number");
        }

        if (!member.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        // Save account
        PartyMember savedMember = saveMember(member);

        // Remove from pending list
        pendingRegistrations.remove(phno);

        return savedMember;
    }

    public PartyMember saveMember(PartyMember member) {
        return memberRepository.save(member);
    }

    public Optional<PartyMember> getPendingRegistration(String phno) {
        return Optional.ofNullable(pendingRegistrations.get(phno));
    }

    public EventCoordinator findEventCoordinatorById(Integer id) {
        return eventCoordinatorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event Coordinator not found with ID: " + id));
    }

}
