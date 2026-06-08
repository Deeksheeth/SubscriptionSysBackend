package com.example.SubscriptionMangSys.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SubscriptionMangSys.DTOs.PlanRequest;
import com.example.SubscriptionMangSys.Model.Plan;
import com.example.SubscriptionMangSys.Repository.PlanRepository;

@Service
public class PlanService {
    
    @Autowired
    private PlanRepository planRepository;

    public Plan createPlan(PlanRequest request){
        Plan plan = new Plan();
        plan.setName(request.getName());
        plan.setPrice(request.getPrice());
        plan.setDurationDays(request.getDurationInDays());
        plan.setType(request.getDurationType());
        plan.setFeatures(request.getFeatures());
        plan.setActive(true);
        
        return planRepository.save(plan);
    }

    public List<Plan> getAllPlans() {
        return planRepository.findByIsActiveTrue(); 
    }

    public void deletePlan(Long id){
        Plan plan = planRepository.findById(id).orElseThrow();
        plan.setActive(false);
        planRepository.save(plan);
    }

    public Plan updatePlan(Long id, PlanRequest request){
        Plan plan = planRepository.findById(id).orElseThrow();
        plan.setPrice(request.getPrice());
        plan.setFeatures(request.getFeatures());
        plan.setDurationDays(request.getDurationInDays());
        return planRepository.save(plan);
    }

}
