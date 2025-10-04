package com.example.blabbercopysubscriptionservice.models;

import lombok.Data;

@Data
public class CreatePostKafkaEvent {
    private Long postId;
    private int authorId;
    private String username;
}
