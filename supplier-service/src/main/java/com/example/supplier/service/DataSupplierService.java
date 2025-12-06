package com.example.supplier.service;

import com.example.supplier.model.Message;
import com.example.supplier.model.PageView;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

@Service
@Slf4j
public class DataSupplierService {
    
    private final Random random = new Random();
    private final AtomicLong messageCount = new AtomicLong(0);
    private final AtomicLong pageViewCount = new AtomicLong(0);
    
    private final String[] sampleMessages = {
        "Hello from Supplier Service",
        "Kafka Streams is powerful",
        "Real-time data processing",
        "Spring Cloud Stream makes it easy",
        "Microservices architecture",
        "Event-driven systems",
        "Distributed computing",
        "Message streaming platform"
    };
    
    private final String[] samplePages = {
        "/home",
        "/products",
        "/about",
        "/contact",
        "/blog",
        "/services",
        "/pricing",
        "/dashboard"
    };
    
    private final String[] sampleUsers = {
        "user1", "user2", "user3", "user4", "user5",
        "user6", "user7", "user8", "user9", "user10"
    };
    
    @Bean
    public Supplier<Message> supplyMessage() {
        return () -> {
            Message message = new Message();
            message.setId(UUID.randomUUID().toString());
            message.setContent(sampleMessages[random.nextInt(sampleMessages.length)]);
            message.setTimestamp(LocalDateTime.now());
            message.setSender("supplier-service");
            
            messageCount.incrementAndGet();
            log.info("📤 Supplied Message #{}: {}", messageCount.get(), message.getContent());
            
            return message;
        };
    }
    
    @Bean
    public Supplier<PageView> supplyPageView() {
        return () -> {
            PageView pageView = new PageView();
            pageView.setUserId(sampleUsers[random.nextInt(sampleUsers.length)]);
            pageView.setPage(samplePages[random.nextInt(samplePages.length)]);
            pageView.setTimestamp(LocalDateTime.now());
            pageView.setDuration((long) (random.nextInt(300) + 10)); // 10-310 seconds
            
            pageViewCount.incrementAndGet();
            log.info("📊 Supplied PageView #{}: {} viewed {}", 
                     pageViewCount.get(), pageView.getUserId(), pageView.getPage());
            
            return pageView;
        };
    }
    
    public long getMessageCount() {
        return messageCount.get();
    }
    
    public long getPageViewCount() {
        return pageViewCount.get();
    }
}
