package com.example.producer.service;

import com.example.producer.model.Message;
import com.example.producer.model.PageView;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class MessageProducerService {
    
    private final StreamBridge streamBridge;
    private final AtomicLong messageCount = new AtomicLong(0);
    private final AtomicLong pageViewCount = new AtomicLong(0);
    
    public MessageProducerService(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }
    
    public Message sendMessage(Message message) {
        message.setId(UUID.randomUUID().toString());
        
        boolean sent = streamBridge.send("sendMessage-out-0", message);
        
        if (sent) {
            messageCount.incrementAndGet();
            log.info("Message sent successfully: {}", message);
        } else {
            log.error("Failed to send message: {}", message);
        }
        
        return message;
    }
    
    public PageView sendPageView(PageView pageView) {
        boolean sent = streamBridge.send("sendPageView-out-0", pageView);
        
        if (sent) {
            pageViewCount.incrementAndGet();
            log.info("PageView sent successfully: {}", pageView);
        } else {
            log.error("Failed to send pageView: {}", pageView);
        }
        
        return pageView;
    }
    
    public long getMessageCount() {
        return messageCount.get();
    }
    
    public long getPageViewCount() {
        return pageViewCount.get();
    }
}
