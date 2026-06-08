package com.example.SubscriptionMangSys.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SubscriptionMangSys.Model.Plan;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    public List<Plan> findByIsActiveTrue();
}
