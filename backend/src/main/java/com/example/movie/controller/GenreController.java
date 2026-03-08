package com.example.movie.controller;

import com.example.movie.entity.Genre;
import com.example.movie.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/genres")
@CrossOrigin(origins = "*")
public class GenreController {
    
    @Autowired
    private GenreService genreService;
    
    /**
     * 获取所有电影类型
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllGenres() {
        Map<String, Object> response = new HashMap<>();
        List<Genre> genres = genreService.getAllGenres();
        
        response.put("success", true);
        response.put("data", genres);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 根据 ID 获取电影类型
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getGenreById(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        Genre genre = genreService.getGenreById(id);
        
        if (genre != null) {
            response.put("success", true);
            response.put("data", genre);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "类型不存在");
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 创建新的电影类型
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createGenre(@RequestBody Genre genre) {
        Map<String, Object> response = new HashMap<>();
        
        // 参数校验
        if (genre.getName() == null || genre.getName().trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "类型名称不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        try {
            Genre savedGenre = genreService.createGenre(genre);
            response.put("success", true);
            response.put("message", "创建成功");
            response.put("data", savedGenre);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "创建失败：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
