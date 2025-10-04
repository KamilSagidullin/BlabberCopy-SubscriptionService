package com.example.blabbercopysubscriptionservice.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashSet;
import java.util.Set;
@Document(collection = "subscriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {
    @Id
    private Integer id;
    private Set<Integer> subscribersId = new HashSet<>();

    public Subscription(int id) {
        this.id = id;
    }
}
