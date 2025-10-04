package com.example.blabbercopysubscriptionservice.web.dto;

import com.example.blabbercopysubscriptionservice.entity.SubscriptionType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ChangeSubscriptionRequest {
    @NotNull
    private int followeeId;
    @NotNull
    private int followerId;
    @NotNull
    private SubscriptionType subscriptionType;
}
