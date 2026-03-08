package com.example.movie.dto;

import lombok.Data;

@Data
public class ChangePasswordRequest {
    private String oldPassword;    // 旧密码
    private String newPassword;    // 新密码
}