package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Favorite {
    
    
    private Long id;
    
    
    private Long userId;
    
    
    private Long movieId;
    
    
    private LocalDateTime createTime;
    
    
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }
}
