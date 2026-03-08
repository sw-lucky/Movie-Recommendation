package com.example.movie.controller;

import com.example.movie.dto.MovieQueryDTO;
import com.example.movie.entity.Movie;
import com.example.movie.service.MovieService;
import com.github.pagehelper.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getMovieById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        Movie movie = movieService.findById(id);
        
        if (movie != null) {
            // 更新评分信息
            Double avgRating = movieService.getAverageRatingByMovieId(id);
            Long ratingCount = movieService.getRatingCountByMovieId(id);
            
            if (avgRating != null) {
                movie.setRating(new java.math.BigDecimal(avgRating.toString()));
                movie.setRatingCount(ratingCount.intValue());
            }
            
            response.put("success", true);
            response.put("data", movie);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "电影不存在");
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllMovies(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> response = new HashMap<>();
        Page<Movie> movies = movieService.findAll(pageNum, pageSize);
        
        response.put("success", true);
        response.put("data", movies);
        response.put("total", movies.getTotal());
        response.put("pageNum", pageNum);
        response.put("pageSize", pageSize);
        return ResponseEntity.ok(response);
    }
    
    // 新增：复杂查询接口
    @PostMapping("/search")
    public ResponseEntity<Map<String, Object>> searchMoviesAdvanced(@RequestBody MovieQueryDTO queryDTO) {
        Map<String, Object> response = new HashMap<>();
        Page<Movie> movies = movieService.findByCondition(queryDTO);
        
        response.put("success", true);
        response.put("data", movies);
        response.put("total", movies.getTotal());
        response.put("pageNum", queryDTO.getPageNum());
        response.put("pageSize", queryDTO.getPageSize());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchMovies(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String director,
            @RequestParam(required = false) Integer genreId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> response = new HashMap<>();
        Page<Movie> movies = null;
        
        if (title != null && !title.isEmpty()) {
            movies = movieService.findByTitle(title, pageNum, pageSize);
        } else if (director != null && !director.isEmpty()) {
            movies = movieService.findByDirector(director, pageNum, pageSize);
        } else if (genreId != null) {
            movies = movieService.findByGenreId(genreId, pageNum, pageSize);
        } else {
            movies = movieService.findAll(pageNum, pageSize);
        }
        
        response.put("success", true);
        response.put("data", movies);
        response.put("total", movies.getTotal());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/top-rated")
    public ResponseEntity<Map<String, Object>> getTopRatedMovies() {
        Map<String, Object> response = new HashMap<>();
        List<Movie> movies = movieService.findTopRatedMovies();
        response.put("success", true);
        response.put("data", movies);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/latest")
    public ResponseEntity<Map<String, Object>> getLatestMovies() {
        Map<String, Object> response = new HashMap<>();
        List<Movie> movies = movieService.findLatestMovies();
        response.put("success", true);
        response.put("data", movies);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createMovie(@RequestBody Movie movie) {
        Map<String, Object> response = new HashMap<>();
        Movie savedMovie = movieService.save(movie);
        response.put("success", true);
        response.put("message", "电影创建成功");
        response.put("data", savedMovie);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        Map<String, Object> response = new HashMap<>();
        Movie existingMovie = movieService.findById(id);
        
        if (existingMovie != null) {
            movie.setId(id);
            Movie updatedMovie = movieService.update(movie);
            response.put("success", true);
            response.put("message", "更新成功");
            response.put("data", updatedMovie);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "电影不存在");
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteMovie(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        Movie existingMovie = movieService.findById(id);
        
        if (existingMovie != null) {
            movieService.deleteById(id);
            response.put("success", true);
            response.put("message", "删除成功");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "电影不存在");
            return ResponseEntity.notFound().build();
        }
    }
}