package com.example.movie.entity;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Admin {
    
    
    private Long id;
    
    
    private String username;
    
    
    private String password;
    
    
    private String role = "admin";
    
    
    private String lastLoginIp;
    
    
    private LocalDateTime lastLoginTime;
    
    
    private Integer status = 1; // 1正常,0禁用
    
    
    private LocalDateTime createTime;
    
    
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }
}
