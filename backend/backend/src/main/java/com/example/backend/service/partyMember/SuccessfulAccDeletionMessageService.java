package com.example.backend.service.partyMember;

import com.example.backend.model.PartyMember;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SuccessfulAccDeletionMessageService {

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    @Value("${twilio.default.countryCode:+91}")
    private String defaultCountryCode;

    public boolean sendSuccessfulDeletionMessage(PartyMember partyMember) {
        try {
            System.out.println(partyMember.getPhno());
            Message.creator(

                    new PhoneNumber(formatPhoneNumber(partyMember.getPhno())),
                    new PhoneNumber(twilioPhoneNumber),
                    "Hello " + partyMember.getName() +
                            "! Your account (username: " + partyMember.getUserName() +
                            ", user id: " + partyMember.getMemberId() +
                            ") has been successfully deleted. We're sorry to see you go. Thank you for your contribution."
            ).create();

            return true;

        } catch (Exception e) {
            System.err.println("Error sending deletion message: " + e.getMessage());
            return false;
        }
    }

    private String formatPhoneNumber(String phoneNumber) {
        phoneNumber = phoneNumber.replaceAll("\\s+", "");
        if (!phoneNumber.startsWith("+")) {
            phoneNumber = defaultCountryCode + phoneNumber;
        }
        return phoneNumber;
    }

}
