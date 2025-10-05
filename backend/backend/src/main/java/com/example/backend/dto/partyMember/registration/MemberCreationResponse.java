package com.example.backend.dto.partyMember.registration;

public class MemberCreationResponse {
    private String status;
    private Object data;


    public MemberCreationResponse() {}

    public MemberCreationResponse(String status, Object data) {
        this.status = status;
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
