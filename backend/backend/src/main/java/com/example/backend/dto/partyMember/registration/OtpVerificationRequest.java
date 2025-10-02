package com.example.backend.dto.partyMember.registration;

public class OtpVerificationRequest {
    private String phno;
    private String otp;

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}
