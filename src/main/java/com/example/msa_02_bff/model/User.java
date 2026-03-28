package com.example.msa_02_bff.model;

import lombok.Data;

@Data
public class User {
    private String id;
    private String fullName;
    private String deliveryAddress;
    private String phoneNumber;
    private String email;

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", fullName='" + fullName + '\'' +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
