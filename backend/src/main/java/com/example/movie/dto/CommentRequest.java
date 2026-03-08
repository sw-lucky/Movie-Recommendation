package com.example.movie.dto;

import lombok.Data;

@Data
public class CommentRequest {
    private Long movieId;
    private String content;
}