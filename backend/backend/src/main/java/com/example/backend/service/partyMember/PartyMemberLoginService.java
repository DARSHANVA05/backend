package com.example.backend.service.partyMember;

import com.example.backend.repository.PartyMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PartyMemberLoginService {

    @Autowired
    private PartyMemberRepository partyMemberRepository;

    public boolean validateLogin(String username, String password) {
        return partyMemberRepository.findByUserNameAndPassword(username, password).isPresent();
    }
}
