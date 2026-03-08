package com.example.movie.dto;

import lombok.Data;

@Data
public class RatingRequest {
    private Long movieId;
    private Integer score; // 1-5星评分
}