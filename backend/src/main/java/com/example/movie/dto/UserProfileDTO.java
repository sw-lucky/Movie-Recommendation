package com.example.movie.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserProfileDTO {
    
    private Long id;
    
    private String username;
    
    private String email;
    
    private String phone;
    
    private String avatar;
    
    private Integer gender;
    
    private LocalDateTime birthday;
    
    private LocalDateTime createTime;
}
