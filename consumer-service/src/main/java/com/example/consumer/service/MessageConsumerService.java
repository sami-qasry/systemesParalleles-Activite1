package com.example.consumer.service;

import com.example.consumer.model.Message;
import com.example.consumer.model.PageView;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

@Service
@Slf4j
public class MessageConsumerService {
    
    private final List<Message> receivedMessages = new ArrayList<>();
    private final List<PageView> receivedPageViews = new ArrayList<>();
    private final AtomicLong messageCount = new AtomicLong(0);
    private final AtomicLong pageViewCount = new AtomicLong(0);
    
    @Bean
    public Consumer<Message> consumeMessage() {
        return message -> {
            log.info("📩 Consumed Message: {}", message);
            receivedMessages.add(message);
            messageCount.incrementAndGet();
            
            // Process the message
            processMessage(message);
        };
    }
    
    @Bean
    public Consumer<PageView> consumePageView() {
        return pageView -> {
            log.info("👁️ Consumed PageView: {}", pageView);
            receivedPageViews.add(pageView);
            pageViewCount.incrementAndGet();
            
            // Process the page view
            processPageView(pageView);
        };
    }
    
    private void processMessage(Message message) {
        // Business logic for processing messages
        log.info("Processing message with ID: {} - Content length: {}", 
                 message.getId(), message.getContent() != null ? message.getContent().length() : 0);
    }
    
    private void processPageView(PageView pageView) {
        // Business logic for processing page views
        log.info("Processing page view for user: {} - Page: {}", 
                 pageView.getUserId(), pageView.getPage());
    }
    
    public List<Message> getReceivedMessages() {
        return new ArrayList<>(receivedMessages);
    }
    
    public List<PageView> getReceivedPageViews() {
        return new ArrayList<>(receivedPageViews);
    }
    
    public long getMessageCount() {
        return messageCount.get();
    }
    
    public long getPageViewCount() {
        return pageViewCount.get();
    }
}
