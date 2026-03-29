package com.bayzdelivery.model.dto.request;

import com.bayzdelivery.model.enums.Role;

public class RegisterPersonRequest extends BaseRequest {
    private String name;
    private String email;
    private String registrationNumber;
    private Role role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "RegisterPersonRequest{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", role=" + role +
                '}';
    }
}
