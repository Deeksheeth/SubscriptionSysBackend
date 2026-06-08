package com.example.SubscriptionMangSys.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SubscriptionMangSys.DTOs.SubscriptionRequest;
import com.example.SubscriptionMangSys.Model.Subscription;
import com.example.SubscriptionMangSys.Service.SubscriptionService;

@RestController
@RequestMapping("/subscription")
public class SubscriptionController {
    
    @Autowired
    private SubscriptionService subscriptionService;

    @PostMapping("/subscribe")
    public Subscription subscribe(@RequestBody SubscriptionRequest request) {
        return subscriptionService.createSubscription(request);
    }

    @PutMapping("/{id}/change")
    public Subscription changePlan(@PathVariable Long id,
                                   @RequestBody Long newPlanId) {
        return subscriptionService.changePlan(id, newPlanId);
    }

    @PutMapping("/{id}/cancel")
    public Subscription cancel(@PathVariable Long id,
                               @RequestBody boolean immediate) {
        return subscriptionService.cancel(id, immediate);
    }
    
    @GetMapping("/{userId}")
    public Subscription getUserSub(@PathVariable Long userId) {
        return subscriptionService.getUserSubscription(userId);
    }

    @DeleteMapping("delete/{userId}")
    public String deleteAccount(@PathVariable Long userId){
        subscriptionService.deleteAccount(userId);
        return "Account Deleted!!";
    }


}   
