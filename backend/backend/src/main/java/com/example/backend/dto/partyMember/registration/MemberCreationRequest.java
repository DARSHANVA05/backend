package com.example.backend.dto.partyMember.registration;

public class MemberCreationRequest {
    private String name;
    private String userName;
    private String phno;
    private String email;
    private String address;
    private String password;
    private Integer age;
    private String aadharno;

    private int eventCoordinatorId;

    public int getEventCoordinatorId() {
        return eventCoordinatorId;
    }

    public void setEventCoordinatorId(int eventCoordinatorId) {
        this.eventCoordinatorId = eventCoordinatorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAadharno() {
        return aadharno;
    }

    public void setAadharno(String aadharno) {
        this.aadharno = aadharno;
    }
}
