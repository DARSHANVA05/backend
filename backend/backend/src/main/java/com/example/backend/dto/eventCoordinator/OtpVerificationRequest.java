package com.example.backend.dto.eventCoordinator;

public class OtpVerificationRequest {

    private String phno;
    private String userName;
    private String otp;

    public OtpVerificationRequest() {}

    public OtpVerificationRequest(String phno, String userName, String otp) {
        this.phno = phno;
        this.userName = userName;
        this.otp = otp;
    }

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}
