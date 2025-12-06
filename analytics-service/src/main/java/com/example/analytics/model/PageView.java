package main.java.com.example.analytics.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageView {
    private String userId;
    private String page;
    private LocalDateTime timestamp;
    private Long duration;
}
