package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    
    
    private Long id;
    
    
    private String username;
    
    
    private String password;
    
    
    private String email;
    
    
    private String phone;
    
    
    private String avatar = "/default.png";
    
    
    private Integer gender = 0; // 0未知,1男,2女
    
    private LocalDateTime birthday;
    
    
    private Integer status = 1; // 1正常,0禁用
    
    
    private LocalDateTime createTime;
    
    
    private LocalDateTime updateTime;
    
    
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}