package com.example.producer.controller;

import com.example.producer.model.Message;
import com.example.producer.model.PageView;
import com.example.producer.service.MessageProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Slf4j
@CrossOrigin(origins = "*")
public class MessageController {
    
    private final MessageProducerService producerService;
    
    public MessageController(MessageProducerService producerService) {
        this.producerService = producerService;
    }
    
    @PostMapping("/messages")
    public ResponseEntity<Message> sendMessage(@RequestBody Message message) {
        log.info("Received request to send message: {}", message);
        Message sentMessage = producerService.sendMessage(message);
        return ResponseEntity.ok(sentMessage);
    }
    
    @PostMapping("/pageviews")
    public ResponseEntity<PageView> sendPageView(@RequestBody PageView pageView) {
        log.info("Received request to send page view: {}", pageView);
        PageView sentPageView = producerService.sendPageView(pageView);
        return ResponseEntity.ok(sentPageView);
    }
    
    @GetMapping("/messages/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalMessages", producerService.getMessageCount());
        stats.put("totalPageViews", producerService.getPageViewCount());
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "producer-service");
        return ResponseEntity.ok(health);
    }
}
