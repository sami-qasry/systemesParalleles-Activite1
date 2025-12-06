package main.java.com.example.analytics.controller;

import com.example.analytics.model.MessageAnalytics;
import com.example.analytics.model.PageViewAnalytics;
import com.example.analytics.service.StreamAnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AnalyticsController {
    
    private final StreamAnalyticsService analyticsService;
    
    public AnalyticsController(StreamAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }
    
    @GetMapping("/analytics/messages")
    public ResponseEntity<Map<String, MessageAnalytics>> getMessageAnalytics() {
        return ResponseEntity.ok(analyticsService.getMessageAnalytics());
    }
    
    @GetMapping("/analytics/pageviews")
    public ResponseEntity<Map<String, PageViewAnalytics>> getPageViewAnalytics() {
        return ResponseEntity.ok(analyticsService.getPageViewAnalytics());
    }
    
    @GetMapping("/analytics/wordcount")
    public ResponseEntity<Map<String, Long>> getWordCount() {
        return ResponseEntity.ok(analyticsService.getWordCountMap());
    }
    
    @GetMapping("/analytics/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalMessagesProcessed", analyticsService.getMessageAnalytics().size());
        stats.put("totalPageViewsProcessed", analyticsService.getPageViewAnalytics().size());
        stats.put("uniqueWords", analyticsService.getWordCountMap().size());
        stats.put("totalWordOccurrences", 
                  analyticsService.getWordCountMap().values().stream()
                      .mapToLong(Long::longValue).sum());
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "analytics-service");
        return ResponseEntity.ok(health);
    }
}
