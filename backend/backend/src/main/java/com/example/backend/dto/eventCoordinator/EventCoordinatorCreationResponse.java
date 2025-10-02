package com.example.backend.dto.eventCoordinator;

public class EventCoordinatorCreationResponse {
    private String status;
    private Object data;

    public EventCoordinatorCreationResponse() {}

    public EventCoordinatorCreationResponse(String status, Object data) {
        this.status = status;
        this.data = data;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }
}
