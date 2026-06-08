package com.example.SubscriptionMangSys.DTOs;

import lombok.Data;

@Data
public class PlanRequest {
    private String name;
    private double price;
    private int durationInDays;
    private String durationType;
    private String features;
}
