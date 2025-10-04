package com.example.blabbercopysubscriptionservice.service;

import com.example.blabbercopysubscriptionservice.entity.Subscription;
import com.example.blabbercopysubscriptionservice.exception.BlabberException;
import com.example.blabbercopysubscriptionservice.repository.SubscriptionRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;

    public Subscription getSubscriptionById(int id){
        return subscriptionRepository.findById(id).orElseThrow(() -> new BlabberException("Subscription with this id was not found"));

    }
    public Subscription addSubscriber(int id,int subscriberId){
        log.info("Add subscriber {} to subscription {}", subscriberId,id);
        var subscription = subscriptionRepository.findById(id).orElse(new Subscription(id));
        subscription.getSubscribersId().add(subscriberId);
        return subscriptionRepository.save(subscription);
    }

    public Subscription removeSubscriber(int id,int subscriberId){
        log.info("Remove subscriber {} from subscription {}",subscriberId,id);
        var subscription = getSubscriptionById(id);
        subscription.getSubscribersId().remove(subscriberId);
        return subscriptionRepository.save(subscription);
    }
    public void deleteSubscriptionById(int id){
        log.info("Delete subscription with id {}", id);
        var subscriptions = subscriptionRepository.findAllBySubscribersIdIn(Set.of(id));
        subscriptions.forEach(it -> it.getSubscribersId().remove(id));
        subscriptionRepository.saveAll(subscriptions);
        subscriptionRepository.deleteById(id);

    }

}
