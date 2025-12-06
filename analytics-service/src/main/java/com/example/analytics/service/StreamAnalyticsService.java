package main.java.com.example.analytics.service;

import com.example.analytics.model.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@Service
@Slf4j
public class StreamAnalyticsService {
    
    private final Map<String, MessageAnalytics> messageAnalytics = new ConcurrentHashMap<>();
    private final Map<String, PageViewAnalytics> pageViewAnalytics = new ConcurrentHashMap<>();
    private final Map<String, Long> wordCountMap = new ConcurrentHashMap<>();
    
    @Bean
    public Function<Message, MessageAnalytics> processMessage() {
        return message -> {
            log.info("🔍 Processing message: {}", message.getId());
            
            MessageAnalytics analytics = new MessageAnalytics();
            analytics.setMessageId(message.getId());
            analytics.setContent(message.getContent());
            analytics.setContentLength(message.getContent() != null ? message.getContent().length() : 0);
            analytics.setWordCount(message.getContent() != null ? 
                                   message.getContent().split("\\s+").length : 0);
            analytics.setProcessedAt(LocalDateTime.now());
            analytics.setStatus("PROCESSED");
            
            messageAnalytics.put(message.getId(), analytics);
            
            log.info("📊 Message analytics created: {} words, {} chars", 
                     analytics.getWordCount(), analytics.getContentLength());
            
            return analytics;
        };
    }
    
    @Bean
    public Function<PageView, PageViewAnalytics> processPageView() {
        return pageView -> {
            log.info("🔍 Processing page view: {} - {}", pageView.getUserId(), pageView.getPage());
            
            PageViewAnalytics analytics = new PageViewAnalytics();
            analytics.setUserId(pageView.getUserId());
            analytics.setPage(pageView.getPage());
            analytics.setDuration(pageView.getDuration());
            analytics.setCategory(categorizePageView(pageView));
            analytics.setProcessedAt(LocalDateTime.now());
            
            String key = pageView.getUserId() + ":" + pageView.getPage();
            pageViewAnalytics.put(key, analytics);
            
            log.info("📊 PageView analytics created: {} category, {} seconds", 
                     analytics.getCategory(), analytics.getDuration());
            
            return analytics;
        };
    }
    
    @Bean
    public Function<KStream<String, Message>, KStream<String, WordCount>> wordCount() {
        return input -> input
            .flatMapValues(message -> {
                if (message.getContent() != null) {
                    return Arrays.asList(message.getContent().toLowerCase().split("\\s+"));
                }
                return Arrays.asList();
            })
            .map((key, word) -> new KeyValue<>(word, word))
            .groupByKey(Grouped.with(Serdes.String(), Serdes.String()))
            .count(Materialized.as("word-counts"))
            .toStream()
            .map((word, count) -> {
                WordCount wc = new WordCount(word, count);
                wordCountMap.put(word, count);
                log.info("📝 Word count: '{}' = {}", word, count);
                return new KeyValue<>(word, wc);
            });
    }
    
    private String categorizePageView(PageView pageView) {
        if (pageView.getDuration() < 30) {
            return "QUICK_VIEW";
        } else if (pageView.getDuration() < 120) {
            return "NORMAL_VIEW";
        } else {
            return "LONG_VIEW";
        }
    }
    
    public Map<String, MessageAnalytics> getMessageAnalytics() {
        return new ConcurrentHashMap<>(messageAnalytics);
    }
    
    public Map<String, PageViewAnalytics> getPageViewAnalytics() {
        return new ConcurrentHashMap<>(pageViewAnalytics);
    }
    
    public Map<String, Long> getWordCountMap() {
        return new ConcurrentHashMap<>(wordCountMap);
    }
}
