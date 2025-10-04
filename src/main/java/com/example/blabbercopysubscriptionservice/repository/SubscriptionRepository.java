package com.example.blabbercopysubscriptionservice.repository;

import com.example.blabbercopysubscriptionservice.entity.Subscription;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
public interface SubscriptionRepository extends MongoRepository<Subscription,Integer> {
    List<Subscription> findAllBySubscribersIdIn(Collection<Integer> subscribersIds);
}
