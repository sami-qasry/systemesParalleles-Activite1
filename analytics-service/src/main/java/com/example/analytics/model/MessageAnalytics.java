package main.java.com.example.analytics.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageAnalytics {
    private String messageId;
    private String content;
    private Integer contentLength;
    private Integer wordCount;
    private LocalDateTime processedAt;
    private String status;
}
