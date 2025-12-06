package com.example.consumer.controller;

import com.example.consumer.model.Message;
import com.example.consumer.model.PageView;
import com.example.consumer.service.MessageConsumerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ConsumerController {
    
    private final MessageConsumerService consumerService;
    
    public ConsumerController(MessageConsumerService consumerService) {
        this.consumerService = consumerService;
    }
    
    @GetMapping("/messages")
    public ResponseEntity<List<Message>> getMessages() {
        return ResponseEntity.ok(consumerService.getReceivedMessages());
    }
    
    @GetMapping("/pageviews")
    public ResponseEntity<List<PageView>> getPageViews() {
        return ResponseEntity.ok(consumerService.getReceivedPageViews());
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalMessagesConsumed", consumerService.getMessageCount());
        stats.put("totalPageViewsConsumed", consumerService.getPageViewCount());
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "consumer-service");
        return ResponseEntity.ok(health);
    }
}
