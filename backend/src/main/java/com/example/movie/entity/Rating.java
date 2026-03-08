package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rating {
    
    
    private Long id;
    
    
    private Long userId;
    
    
    private Long movieId;
    
    
    private Integer score; // 1-5星评分
    
    
    private LocalDateTime createTime;
    
    
    private LocalDateTime updateTime;
    
    
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}