package com.example.backend.controller.login;

import com.example.backend.dto.login.LoginRequest;
import com.example.backend.dto.login.LoginResponse;
import com.example.backend.service.partyMember.PartyMemberLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/party-member")
public class PartyMemberLoginController {

    @Autowired
    private PartyMemberLoginService partyMemberLoginService;

    @CrossOrigin(origins = "*")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        boolean success = partyMemberLoginService.validateLogin(request.getUsername(), request.getPassword());
        if (success) {
            return ResponseEntity.ok(new LoginResponse("success", "Party member login successful"));
        } else {
            return ResponseEntity.badRequest().body(new LoginResponse("error", "Invalid party member credentials"));
        }
    }
}
