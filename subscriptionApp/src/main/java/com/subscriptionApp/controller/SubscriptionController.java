package com.subscriptionApp.controller;

import com.subscriptionApp.entity.Subscription;
import com.subscriptionApp.entity.SubscriptionPlan;
import com.subscriptionApp.entity.User;
import com.subscriptionApp.service.SubscriptionPlanService;
import com.subscriptionApp.service.SubscriptionService;
import com.subscriptionApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    private final UserService userService;
    private final SubscriptionPlanService subscriptionPlanService;

    @PostMapping
    public ResponseEntity<Subscription> createSubscription(@RequestParam Long userId, @RequestParam Long planId) {
        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        SubscriptionPlan plan = subscriptionPlanService.getPlanById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        return ResponseEntity.ok(subscriptionService.createSubscription(user, plan));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Subscription>> getUserSubscriptions(@PathVariable Long userId) {
        return ResponseEntity.ok(subscriptionService.getUserSubscriptions(userId));
    }
}
