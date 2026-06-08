package com.example.SubscriptionMangSys.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Subscription {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long subId;

    @ManyToOne
    private User user;

    @ManyToOne
    private Plan plan;

    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private Long nextPlanId;
    private boolean autoRenew;
}
