package com.example.movie.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String identifier; // 可以是用户名、邮箱或手机号
    private String password;
}