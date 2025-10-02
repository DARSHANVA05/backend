package com.example.backend.service.partyMember;

import com.example.backend.model.PartyMember;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SuccessfulAccCreationMessageService {

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    @Value("${twilio.default.countryCode:+91}") // Default country code
    private String defaultCountryCode;

    public boolean sendSuccessfulMessage(PartyMember partyMember) {
        try {

            Message.creator(
                    new PhoneNumber(formatPhoneNumber(partyMember.getPhno())),
                    new PhoneNumber(twilioPhoneNumber),
                "Hello "+partyMember.getName()+"! Your account (username: "+partyMember.getUserName()+" user id"+partyMember.getMemberId()+") is successfully created. Welcome to our party! Let’s build a better future together."
            ).create();

            return true;

        } catch (Exception e) {
            System.err.println("Error sending OTP: " + e.getMessage());
            return false;
        }
    }

    private String formatPhoneNumber(String phoneNumber) {
        phoneNumber = phoneNumber.replaceAll("\\s+", ""); // Remove spaces
        if (!phoneNumber.startsWith("+")) {
            phoneNumber = defaultCountryCode + phoneNumber; // Add country code
        }
        return phoneNumber;
    }

}
