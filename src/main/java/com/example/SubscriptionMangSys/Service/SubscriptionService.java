package com.example.SubscriptionMangSys.Service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.SubscriptionMangSys.DTOs.SubscriptionRequest;
import com.example.SubscriptionMangSys.Model.Plan;
import com.example.SubscriptionMangSys.Model.Subscription;
import com.example.SubscriptionMangSys.Model.User;
import com.example.SubscriptionMangSys.Repository.PlanRepository;
import com.example.SubscriptionMangSys.Repository.SubscriptionRepository;
import com.example.SubscriptionMangSys.Repository.UserRepository;

@Service
public class SubscriptionService {
    
    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private PlanRepository planRepository;

    @Autowired
    private UserRepository userRepository;

    public Subscription createSubscription(@RequestBody SubscriptionRequest request){
        User user = userRepository.findById(request.getUserId()).orElseThrow();
        boolean subPlan = subscriptionRepository.existsByUser_UserIdAndStatus(request.getUserId(), "Active");
        if(subPlan) {
            throw new RuntimeException("User already has active subscription");
        }
        Plan plan = planRepository.findById(request.getPlanId()).orElseThrow();

        Subscription sub = new Subscription();
        sub.setUser(user);
        sub.setPlan(plan);
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusDays(plan.getDurationDays()));
        sub.setStatus("ACTIVE");
        sub.setAutoRenew(true);
        return subscriptionRepository.save(sub);
    }

    public Subscription changePlan(Long userId, Long newPlanId) {
        Subscription sub = subscriptionRepository
            .findByUser_UserIdAndStatus(userId, "ACTIVE")
            .orElseThrow(() -> new RuntimeException("No active subscription"));

        // Subscription sub = subscriptionRepository.findById(subId).orElseThrow();
        Plan newPlan = planRepository.findById(newPlanId).orElseThrow();

        if (sub.getPlan().getId().equals(newPlanId)) {
            throw new RuntimeException("Already subscribed to this plan");
        }


        if(sub.getPlan().getType().equals("MONTHLY")){
            sub.setPlan(newPlan);
            sub.setStartDate(LocalDate.now());
            sub.setEndDate(LocalDate.now().plusDays(newPlan.getDurationDays()));
        }

        return subscriptionRepository.save(sub);
    }

    public Subscription cancel(Long subId, boolean immediate) {
        Subscription sub = subscriptionRepository.findById(subId).orElseThrow();

        if(immediate) {
            sub.setStatus("CANCELLED");
            sub.setEndDate(LocalDate.now());
        } else {
            sub.setAutoRenew(false);
        }

        return subscriptionRepository.save(sub);
    }

    public Subscription getUserSubscription(Long userId) {
        return subscriptionRepository
            .findByUser_UserIdAndStatus(userId, "ACTIVE")
            .orElseThrow(() -> new RuntimeException("No active subscription"));
    }

    public void deleteAccount(Long userId){
        Subscription sub = subscriptionRepository.findByUser_UserId(userId)
        .orElseThrow(()-> new RuntimeException("No account found"));
        subscriptionRepository.delete(sub);
    }

}
