package com.example.producer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageView {
    private String userId;
    private String page;
    private LocalDateTime timestamp;
    private Long duration;
    
    public PageView(String userId, String page) {
        this.userId = userId;
        this.page = page;
        this.timestamp = LocalDateTime.now();
    }
}
