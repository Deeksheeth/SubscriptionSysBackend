package com.example.SubscriptionMangSys.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SubscriptionMangSys.Model.Subscription;
import com.example.SubscriptionMangSys.Model.User;


public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    boolean existsByUser_UserIdAndStatus(Long userId, String status);

    Optional<User> findByUserAndStatus(User user, String string);

    Optional<Subscription> findByUser_UserIdAndStatus(Long userId, String status);

    public Optional<Subscription> findByUser_UserId(Long userId);

}
