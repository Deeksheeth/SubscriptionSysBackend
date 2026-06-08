package com.example.SubscriptionMangSys.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SubscriptionMangSys.Model.User;


public interface UserRepository extends JpaRepository<User, Long>{
    
}
