package main.java.com.example.analytics.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageViewAnalytics {
    private String userId;
    private String page;
    private Long duration;
    private String category;
    private LocalDateTime processedAt;
}
