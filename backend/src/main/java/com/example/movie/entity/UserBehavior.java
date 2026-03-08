package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserBehavior {
    
    
    private Long id;
    
    
    private Long userId;
    
    
    private Long movieId;
    
    
    private Integer behaviorType; // 1浏览,2评分,3收藏,4评论
    
    
    private LocalDateTime createTime;
    
    
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }
}
