package com.example.SubscriptionMangSys.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SubscriptionMangSys.DTOs.PlanRequest;
import com.example.SubscriptionMangSys.Model.Plan;
import com.example.SubscriptionMangSys.Service.PlanService;

@RestController
@RequestMapping("/plans")
public class PlanController {
    
    @Autowired
    private PlanService service;

    @PostMapping
    public Plan create(@RequestBody PlanRequest request) {
        return service.createPlan(request);
    }

    @GetMapping
    public List<Plan> getAll() {
        return service.getAllPlans();
    }

    @PutMapping("/update/{id}")
    public Plan update(@PathVariable Long id, @RequestBody PlanRequest request) {
        return service.updatePlan(id, request);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePlan(id);
        return "Plan deleted";
    }
}
