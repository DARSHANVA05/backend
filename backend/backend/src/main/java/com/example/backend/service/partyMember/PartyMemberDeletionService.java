package com.example.backend.service.partyMember;

import com.example.backend.model.PartyMember;
import com.example.backend.repository.PartyMemberRepository;
import com.example.backend.service.partyMember.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class PartyMemberDeletionService {

    @Autowired
    private PartyMemberRepository memberRepository;

    @Autowired
    private OtpService otpService;

    private final Map<Integer, PartyMember> pendingDeletions = new HashMap<>();

    /**
     * Step 1 — Request OTP for deletion
     */
    public String requestDeletionOtp(int memberId, String username, String password) {
        PartyMember member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        if (!member.getUserName().equals(username) || !member.getPassword().equals(password)) {
            throw new RuntimeException("Invalid username or password");
        }

        String otp = String.format("%06d", new Random().nextInt(999999));
        member.setOtp(otp);

        pendingDeletions.put(memberId, member);

        boolean otpSent = otpService.sendOtpAccountDeletion(member.getPhno(), otp, member.getName());
        if (!otpSent) {
            throw new RuntimeException("Failed to send OTP to " + member.getPhno());
        }

        return "OTP sent successfully to " + member.getPhno();
    }

    /**
     * Step 2 — Verify OTP and perform soft delete
     */
    public void confirmDeletion(int memberId, String username, String otp) {
        PartyMember member = pendingDeletions.get(memberId);

        if (member == null) {
            throw new RuntimeException("No pending deletion found for this member");
        }

        if (!member.getUserName().equals(username)) {
            throw new RuntimeException("Username mismatch");
        }

        if (!member.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        // Soft delete
        member.setActive(false);
        memberRepository.save(member);

        pendingDeletions.remove(memberId);
    }

    public Optional<PartyMember> getPendingDeletion(Long memberId) {
        return Optional.ofNullable(pendingDeletions.get(memberId));
    }

    public PartyMember getMemberById(int memberId) {
        Optional<PartyMember> optionalMember = memberRepository.findById(memberId);
        if (optionalMember.isPresent()) {
            return optionalMember.get();
        } else {
            throw new RuntimeException("Member with ID " + memberId + " not found.");
        }
    }
}
