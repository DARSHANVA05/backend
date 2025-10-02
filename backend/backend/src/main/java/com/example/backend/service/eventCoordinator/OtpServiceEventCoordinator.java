package com.example.backend.service.eventCoordinator;

import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
class OtpServiceForEventCoordinator {

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    @Value("${twilio.default.countryCode:+91}")
    private String defaultCountryCode;

    public boolean sendOtpAccountCreation(String phoneNumber, String otp, String name) {
        try {
            Message.creator(
                    new PhoneNumber(formatPhoneNumber(phoneNumber)),
                    new PhoneNumber(twilioPhoneNumber),
                    "Hello " + name + "! Your OTP to complete your Event Coordinator registration is: " + otp +
                            ". Thank you for joining us in building a better future."
            ).create();

            System.out.println("OTP sent successfully to " + phoneNumber);
            return true;

        } catch (Exception e) {
            System.err.println("Error sending OTP: " + e.getMessage());
            return false;
        }
    }

    public boolean sendOtpAccountDeletion(String phoneNumber, String otp, String name) {
        try {
            String message = "Hello " + name + "! Your OTP for Event Coordinator account deletion is: " + otp +
                    ". If you didn't request this, please contact support.";
            Message.creator(
                    new PhoneNumber(formatPhoneNumber(phoneNumber)),
                    new PhoneNumber(twilioPhoneNumber),
                    message
            ).create();

            return true;
        } catch (Exception e) {
            System.err.println("Error sending OTP: " + e.getMessage());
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
