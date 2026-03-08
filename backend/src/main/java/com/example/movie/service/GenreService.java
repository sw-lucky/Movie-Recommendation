package com.example.movie.service;

import com.example.movie.entity.Genre;
import com.example.movie.mapper.GenreMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {
    
    @Autowired
    private GenreMapper genreMapper;
    
    public List<Genre> getAllGenres() {
        return genreMapper.selectAll();
    }
    
    public Genre getGenreById(Integer id) {
        return genreMapper.selectById(id);
    }
    
    /**
     * 创建新的电影类型
     */
    public Genre createGenre(Genre genre) {
        // 检查名称是否已存在
        List<Genre> allGenres = genreMapper.selectAll();
        for (Genre g : allGenres) {
            if (g.getName().equals(genre.getName())) {
                throw new IllegalArgumentException("该类型已存在");
            }
        }
        
        genreMapper.insert(genre);
        return genre;
    }
}
