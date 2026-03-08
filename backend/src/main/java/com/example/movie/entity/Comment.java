package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    
    
    private Long id;
    
    
    private Long userId;
    
    
    private Long movieId;
    
    
    private String content;
    
    
    private Integer likeCount = 0;
    
    
    private Integer status = 1; // 1正常,0删除
    
    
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
