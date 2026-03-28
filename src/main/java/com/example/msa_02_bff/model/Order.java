package com.example.msa_02_bff.model;

import lombok.Data;

import java.util.List;

@Data
public class Order {
    private String id;
    //       private String userId;
    private Integer totalAmt;
    private String currency;
    private List<String> products;

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", totalAmt=" + totalAmt +
                ", currency='" + currency + '\'' +
                ", products=" + products +
                '}';
    }
}
