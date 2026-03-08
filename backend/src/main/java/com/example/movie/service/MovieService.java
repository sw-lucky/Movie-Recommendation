package com.example.movie.service;

import com.example.movie.dto.MovieQueryDTO;
import com.example.movie.entity.Movie;
import com.example.movie.mapper.MovieMapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovieService {
    
    @Autowired
    private MovieMapper movieMapper;
    
    public Movie findById(Long id) {
        return movieMapper.selectById(id);
    }
    
    public Page<Movie> findByTitle(String title, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return movieMapper.selectByTitle(title);
    }
    
    public Page<Movie> findByDirector(String director, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return movieMapper.selectByDirector(director);
    }
    
    public List<Movie> findTopRatedMovies() {
        return movieMapper.selectTopRatedMovies();
    }
    
    public List<Movie> findLatestMovies() {
        return movieMapper.selectLatestMovies();
    }
    
    public Page<Movie> findByGenreId(Integer genreId, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return movieMapper.selectByGenreId(genreId);
    }
    
    // 复杂查询方法
    public Page<Movie> findByCondition(MovieQueryDTO queryDTO) {
        PageHelper.startPage(queryDTO.getPageNum(), queryDTO.getPageSize());
        return movieMapper.selectByCondition(queryDTO);
    }
    
    public Double getAverageRatingByMovieId(Long movieId) {
        return movieMapper.getAverageRatingByMovieId(movieId);
    }
    
    public Long getRatingCountByMovieId(Long movieId) {
        return movieMapper.getRatingCountByMovieId(movieId);
    }
    
    public Movie save(Movie movie) {
        movieMapper.insert(movie);
        return movie;
    }
    
    public Movie update(Movie movie) {
        movieMapper.update(movie);
        return movie;
    }
    
    public void deleteById(Long id) {
        movieMapper.deleteById(id);
    }
    
    public Page<Movie> findAll(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return movieMapper.selectAll();
    }
}