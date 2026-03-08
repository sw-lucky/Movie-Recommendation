package com.example.movie.service;

import com.example.movie.entity.Favorite;
import com.example.movie.mapper.FavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    public Favorite addFavorite(Long userId, Long movieId) {
        // 检查是否已收藏
        Favorite existing = favoriteMapper.selectByUserIdAndMovieId(userId, movieId);
        if (existing != null) {
            return existing;
        }
        
        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setMovieId(movieId);
        favoriteMapper.insert(favorite);
        return favorite;
    }

    public List<Favorite> findByUserId(Long userId) {
        return favoriteMapper.selectByUserId(userId);
    }

    public boolean removeFavorite(Long userId, Long movieId) {
        return favoriteMapper.deleteByUserIdAndMovieId(userId, movieId) > 0;
    }

    public boolean isFavorite(Long userId, Long movieId) {
        return favoriteMapper.selectByUserIdAndMovieId(userId, movieId) != null;
    }
}
