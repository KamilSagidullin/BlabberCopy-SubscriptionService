package com.example.blabbercopysubscriptionservice.web.controller;

import com.example.blabbercopysubscriptionservice.entity.SubscriptionType;
import com.example.blabbercopysubscriptionservice.service.SubscriptionService;
import com.example.blabbercopysubscriptionservice.web.dto.ChangeSubscriptionRequest;
import com.example.blabbercopysubscriptionservice.web.dto.SubscriptionDto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
@Slf4j
public class SubscriptionController {
    private final SubscriptionService subscriptionService;
    @PostMapping
    @PreAuthorize("hasRole('ROLE_CORE_SERVICE')")
    public ResponseEntity<SubscriptionDto> changeSubscription(@RequestBody ChangeSubscriptionRequest request){
        if (request.getSubscriptionType() == SubscriptionType.SUBSCRIBE){
            subscriptionService.addSubscriber(request.getFolloweeId(), request.getFollowerId());
        }
        else{
            subscriptionService.removeSubscriber(request.getFolloweeId(), request.getFollowerId());
        }
        var updatedSubscription = subscriptionService.getSubscriptionById(request.getFolloweeId());
        return ResponseEntity.ok(new SubscriptionDto(updatedSubscription.getId(),updatedSubscription.getSubscribersId()));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_CORE_SERVICE')")
    public ResponseEntity<Void> deleteSubscription(@PathVariable int id){
        log.info("Delete subscription {}", id);
        subscriptionService.deleteSubscriptionById(id);
        return ResponseEntity.noContent().build();
    }


}
