package com.example.producer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Message {
    private String id;
    private String content;
    private LocalDateTime timestamp;
    private String sender;
    
    public Message(String content) {
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }
}
