package com.example.msa_02_bff.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserAggregated {
    private User user;
    private List<Order> orders;

    @Override
    public String toString() {
        return "UserAggregated{" +
                "user=" + user +
                ", orders=" + orders +
                '}';
    }
}
