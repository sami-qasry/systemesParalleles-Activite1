package main.java.com.example.dashboard.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class AnalyticsPollingService {
    
    private final SimpMessagingTemplate messagingTemplate;
    private final RestTemplate restTemplate;
    
    @Value("${analytics.service.url}")
    private String analyticsServiceUrl;
    
    public AnalyticsPollingService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
        this.restTemplate = new RestTemplate();
    }
    
    @Scheduled(fixedDelayString = "${analytics.refresh.interval}")
    public void pollAnalytics() {
        try {
            // Fetch analytics data
            Map<String, Object> stats = fetchStats();
            Map<String, Object> wordCount = fetchWordCount();
            Map<String, Object> messageAnalytics = fetchMessageAnalytics();
            Map<String, Object> pageViewAnalytics = fetchPageViewAnalytics();
            
            // Combine all data
            Map<String, Object> dashboardData = new HashMap<>();
            dashboardData.put("stats", stats);
            dashboardData.put("wordCount", wordCount);
            dashboardData.put("messageAnalytics", messageAnalytics);
            dashboardData.put("pageViewAnalytics", pageViewAnalytics);
            dashboardData.put("timestamp", System.currentTimeMillis());
            
            // Send to WebSocket clients
            messagingTemplate.convertAndSend("/topic/analytics", dashboardData);
            
            log.debug("Analytics data sent to WebSocket clients");
            
        } catch (Exception e) {
            log.error("Error polling analytics: {}", e.getMessage());
        }
    }
    
    private Map<String, Object> fetchStats() {
        try {
            String url = analyticsServiceUrl + "/analytics/stats";
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            log.error("Error fetching stats: {}", e.getMessage());
            return new HashMap<>();
        }
    }
    
    private Map<String, Object> fetchWordCount() {
        try {
            String url = analyticsServiceUrl + "/analytics/wordcount";
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            log.error("Error fetching word count: {}", e.getMessage());
            return new HashMap<>();
        }
    }
    
    private Map<String, Object> fetchMessageAnalytics() {
        try {
            String url = analyticsServiceUrl + "/analytics/messages";
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            log.error("Error fetching message analytics: {}", e.getMessage());
            return new HashMap<>();
        }
    }
    
    private Map<String, Object> fetchPageViewAnalytics() {
        try {
            String url = analyticsServiceUrl + "/analytics/pageviews";
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            log.error("Error fetching page view analytics: {}", e.getMessage());
            return new HashMap<>();
        }
    }
}
