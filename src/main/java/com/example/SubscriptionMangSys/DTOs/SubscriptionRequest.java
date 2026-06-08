package com.example.SubscriptionMangSys.DTOs;

import lombok.Data;

@Data
public class SubscriptionRequest {
    private Long userId;
    private Long planId;
}
