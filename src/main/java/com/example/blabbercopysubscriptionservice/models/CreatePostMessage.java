package com.example.blabbercopysubscriptionservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePostMessage {
    private Long postId;
    private int authorId;
    private String message;
}
