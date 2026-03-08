package com.example.movie.controller;

import com.example.movie.dto.CommentRequest;
import com.example.movie.entity.Comment;
import com.example.movie.service.CommentService;
import com.example.movie.util.JwtUtil;
import com.github.pagehelper.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> postComment(@RequestBody CommentRequest commentRequest, HttpServletRequest request) {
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
                
                Comment comment = new Comment();
                comment.setUserId(userId);
                comment.setMovieId(commentRequest.getMovieId());
                comment.setContent(commentRequest.getContent());
                
                Comment savedComment = commentService.save(comment);
                
                response.put("success", true);
                response.put("message", "评论成功");
                response.put("data", savedComment);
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

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<Map<String, Object>> getMovieComments(
            @PathVariable Long movieId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Map<String, Object> response = new HashMap<>();
        Page<Comment> comments = commentService.findByMovieId(movieId, pageNum, pageSize);
        
        response.put("success", true);
        response.put("data", comments);
        response.put("total", comments.getTotal());
        response.put("pageNum", pageNum);
        response.put("pageSize", pageSize);
        return ResponseEntity.ok(response);
    }
}