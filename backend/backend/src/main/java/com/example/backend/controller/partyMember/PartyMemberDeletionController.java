package com.example.backend.controller.partyMember;


import com.example.backend.dto.partyMember.registration.MemberCreationResponse;

import com.example.backend.dto.partyMember.registration.softDelete.MemberDeletionRequest;
import com.example.backend.dto.partyMember.registration.softDelete.OtpDeletionRequest;
import com.example.backend.service.partyMember.PartyMemberDeletionService;
import com.example.backend.service.partyMember.SuccessfulAccDeletionMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/party-member")
public class PartyMemberDeletionController {

    @Autowired
    private PartyMemberDeletionService memberService;

    @Autowired
    private SuccessfulAccDeletionMessageService successfulAccDeletionMessageService;

    @CrossOrigin(origins = "*")
    @DeleteMapping("/deletion")
    public ResponseEntity<MemberCreationResponse> requestDeletion(@RequestBody MemberDeletionRequest request) {
        try {
            String message = memberService.requestDeletionOtp(
                    request.getMemberId(), request.getUsername(), request.getPassword()
            );

            return ResponseEntity.ok(new MemberCreationResponse("success", Map.of("message", message)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MemberCreationResponse("error", e.getMessage()));
        }
    }

    @CrossOrigin(origins = "*")
    @DeleteMapping("/otp-validation")
    public ResponseEntity<MemberCreationResponse> confirmDeletion(@RequestBody OtpDeletionRequest request) {
        try {
            memberService.confirmDeletion(request.getMemberId(), request.getUsername(), request.getOtp());
            successfulAccDeletionMessageService.sendSuccessfulDeletionMessage(memberService.getMemberById(request.getMemberId()));
            return ResponseEntity.ok(new MemberCreationResponse("success", Map.of("message", "Account successfully deactivated")));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MemberCreationResponse("error", e.getMessage()));
        }
    }


}
