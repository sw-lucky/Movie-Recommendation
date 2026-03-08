package com.example.movie.service;

import com.example.movie.entity.Rating;
import com.example.movie.mapper.RatingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RatingService {

    @Autowired
    private RatingMapper ratingMapper;

    public Rating save(Rating rating) {
        ratingMapper.insert(rating);
        return rating;
    }

    public List<Rating> findByUserId(Long userId) {
        return ratingMapper.selectByUserId(userId);
    }

    public List<Rating> findByMovieId(Long movieId) {
        return ratingMapper.selectByMovieId(movieId);
    }
}