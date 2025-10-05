package com.example.backend.controller.partyMember;

import com.example.backend.dto.partyMember.registration.MemberCreationRequest;
import com.example.backend.dto.partyMember.registration.MemberCreationResponse;
import com.example.backend.dto.partyMember.registration.OtpVerificationRequest;
import com.example.backend.model.PartyMember;
import com.example.backend.repository.EventCoordinatorRepository;
import com.example.backend.service.partyMember.SuccessfulAccCreationMessageService;
import com.example.backend.service.partyMember.PartyMemberCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/party-member")
public class PartyMemberCreationController {

    private final PartyMemberCreationService memberService;

    @Autowired
    private SuccessfulAccCreationMessageService successfulAccCreationMessageService;

    public PartyMemberCreationController(PartyMemberCreationService memberService) {
        this.memberService = memberService;
    }

    private EventCoordinatorRepository eventCoordinatorRepository;

    /**
     * Step 1 — Request OTP (save member temporarily)
     */
    @CrossOrigin(origins = "*")
    @PostMapping("/register")
    public ResponseEntity<MemberCreationResponse> requestOtp(@RequestBody MemberCreationRequest request) {
        try {
            PartyMember member = new PartyMember();

            String username = request.getUserName().trim().toLowerCase();
            if (username.equals("admin")) {
                return ResponseEntity.badRequest()
                        .body(new MemberCreationResponse("error", "Username 'admin' is not allowed."));
            }

            if (username.startsWith("ec")) {
                return ResponseEntity.badRequest()
                        .body(new MemberCreationResponse("error", "Username cannot start with 'ec'."));
            }

            member.setName(request.getName());
            member.setUserName(request.getUserName());
            member.setPhno(request.getPhno());
            member.setEmail(request.getEmail());
            member.setAddress(request.getAddress());
            member.setPassword(request.getPassword());
            member.setAge(request.getAge());
            member.setAadharno(request.getAadharno());
            member.setEventCoordinator(memberService.findEventCoordinatorById(request.getEventCoordinatorId()));
            String otp = memberService.addMember(member);

            return ResponseEntity.ok(new MemberCreationResponse("success", Map.of("otp", otp)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MemberCreationResponse("error", e.getMessage()));
        }
    }

    /**
     * Step 2 — Verify OTP and create account
     */
    @CrossOrigin(origins = "*")
    @PostMapping("/verify-otp")
    public ResponseEntity<MemberCreationResponse> verifyOtp(@RequestBody OtpVerificationRequest request) {
        try {
            PartyMember savedMember = memberService.verifyOtp(request.getPhno(), request.getOtp());

            Map<String, Object> data = new HashMap<>();
            data.put("memberId", savedMember.getMemberId());
            data.put("name", savedMember.getName());
            data.put("email", savedMember.getEmail());
            data.put("userName", savedMember.getUserName());
            successfulAccCreationMessageService.sendSuccessfulMessage(savedMember);
            return ResponseEntity.ok(new MemberCreationResponse("success", data));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MemberCreationResponse("error", e.getMessage()));
        }
    }
}
