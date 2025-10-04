package com.example.blabbercopysubscriptionservice.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDto {
    private int id;
    private Set<Integer> subscriptionsId = new HashSet<>();

}
