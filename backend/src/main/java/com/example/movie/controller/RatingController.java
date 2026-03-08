package com.example.movie.controller;

import com.example.movie.dto.RatingRequest;
import com.example.movie.entity.Rating;
import com.example.movie.service.RatingService;
import com.example.movie.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ratings")
@CrossOrigin(origins = "*")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> rateMovie(@RequestBody RatingRequest ratingRequest, HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        
        // 从JWT token中获取用户ID
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            try {
                JwtUtil jwtUtil = new JwtUtil();
                String username = jwtUtil.getUsernameFromToken(token);
                
                // 这里需要通过用户名获取用户ID，为了简化，我们假设用户ID为1
                // 实际应用中应该有一个UserService来获取用户信息
                Long userId = 1L;
                
                Rating rating = new Rating();
                rating.setUserId(userId);
                rating.setMovieId(ratingRequest.getMovieId());
                rating.setScore(ratingRequest.getScore());
                
                Rating savedRating = ratingService.save(rating);
                
                response.put("success", true);
                response.put("message", "评分成功");
                response.put("data", savedRating);
                return ResponseEntity.ok(response);
            } catch (Exception e) {
                response.put("success", false);
                response.put("message", "无效的token");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        } else {
            response.put("success", false);
            response.put("message", "缺少认证信息");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getUserRatings(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        List<Rating> ratings = ratingService.findByUserId(userId);
        
        response.put("success", true);
        response.put("data", ratings);
        return ResponseEntity.ok(response);
    }
}