package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    
    
    private Long id;
    
    
    private String title;
    
    
    private String originalTitle;
    
    
    private String poster;
    
    
    private String director;
    
    
    private String actors;
    
    
    private String description;
    
    
    private LocalDate releaseDate;
    
    
    private String country;
    
    
    private String language;
    
    private Integer duration;
    
    
    private BigDecimal rating = BigDecimal.ZERO;
    
    
    private Integer ratingCount = 0;
    
    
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
