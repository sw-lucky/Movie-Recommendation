package com.example.movie.controller;

import com.example.movie.dto.ChangePasswordRequest;
import com.example.movie.dto.LoginRequest;
import com.example.movie.dto.LoginResponse;
import com.example.movie.dto.RegisterRequest;
import com.example.movie.dto.UserProfileDTO;
import com.example.movie.entity.Comment;
import com.example.movie.entity.Favorite;
import com.example.movie.entity.Rating;
import com.example.movie.entity.User;
import com.example.movie.service.CommentService;
import com.example.movie.service.FavoriteService;
import com.example.movie.service.RatingService;
import com.example.movie.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private CommentService commentService;
    
    @Autowired
    private RatingService ratingService;
    
    @Autowired
    private FavoriteService favoriteService;
    
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody RegisterRequest registerRequest) {
        Map<String, Object> response = new HashMap<>();
        
        // 参数校验
        if (registerRequest.getUsername() == null || registerRequest.getUsername().trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "用户名不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (registerRequest.getPassword() == null || registerRequest.getPassword().length() < 6) {
            response.put("success", false);
            response.put("message", "密码长度不能少于6位");
            return ResponseEntity.badRequest().body(response);
        }
        
        // 检查用户名是否已存在
        if (userService.existsByUsername(registerRequest.getUsername())) {
            response.put("success", false);
            response.put("message", "用户名已存在");
            return ResponseEntity.badRequest().body(response);
        }
        
        // 检查邮箱是否已存在
        if (registerRequest.getEmail() != null && !registerRequest.getEmail().trim().isEmpty()) {
            if (userService.existsByEmail(registerRequest.getEmail())) {
                response.put("success", false);
                response.put("message", "邮箱已被注册");
                return ResponseEntity.badRequest().body(response);
            }
        }
        
        // 检查手机号是否已存在
        if (registerRequest.getPhone() != null && !registerRequest.getPhone().trim().isEmpty()) {
            if (userService.existsByPhone(registerRequest.getPhone())) {
                response.put("success", false);
                response.put("message", "手机号已被注册");
                return ResponseEntity.badRequest().body(response);
            }
        }
        
        // 注册用户
        User user = userService.register(registerRequest);
        response.put("success", true);
        response.put("message", "注册成功");
        response.put("data", user);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> response = new HashMap<>();
        
        // 参数校验
        if (loginRequest.getIdentifier() == null || loginRequest.getIdentifier().trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "登录标识不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (loginRequest.getPassword() == null || loginRequest.getPassword().trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "密码不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        LoginResponse loginResponse = userService.login(loginRequest);
        
        if (loginResponse != null) {
            response.put("success", true);
            response.put("message", "登录成功");
            response.put("data", loginResponse);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "用户名或密码错误");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/{id}/change-password")
    public ResponseEntity<Map<String, Object>> changePassword(
            @PathVariable Long id,
            @RequestBody ChangePasswordRequest changePasswordRequest) {
        Map<String, Object> response = new HashMap<>();
        
        // 参数校验
        if (changePasswordRequest.getOldPassword() == null || changePasswordRequest.getOldPassword().trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "旧密码不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (changePasswordRequest.getNewPassword() == null || changePasswordRequest.getNewPassword().trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "新密码不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (changePasswordRequest.getNewPassword().length() < 6) {
            response.put("success", false);
            response.put("message", "新密码长度不能少于6位");
            return ResponseEntity.badRequest().body(response);
        }
        
        boolean success = userService.changePassword(id, changePasswordRequest);
        
        if (success) {
            response.put("success", true);
            response.put("message", "密码修改成功");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "旧密码错误或用户不存在");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        User user = userService.findById(id);
        
        if (user != null) {
            response.put("success", true);
            response.put("data", user);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        User existingUser = userService.findById(id);
        
        if (existingUser != null) {
            user.setId(id);
            User updatedUser = userService.update(user);
            response.put("success", true);
            response.put("message", "更新成功");
            response.put("data", updatedUser);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 获取个人信息（不包含密码）
     */
    @GetMapping("/{id}/profile")
    public ResponseEntity<Map<String, Object>> getUserProfile(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        User user = userService.findById(id);
        
        if (user != null) {
            UserProfileDTO profileDTO = userService.toUserProfileDTO(user);
            response.put("success", true);
            response.put("data", profileDTO);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * 更新个人信息
     */
    @PutMapping("/{id}/profile")
    public ResponseEntity<Map<String, Object>> updateProfile(
            @PathVariable Long id,
            @RequestBody UserProfileDTO profileDTO) {
        Map<String, Object> response = new HashMap<>();
        User existingUser = userService.findById(id);
        
        if (existingUser == null) {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
        
        // 只更新允许的字段
        if (profileDTO.getEmail() != null) {
            // 检查邮箱是否已被其他用户使用
            User existingEmail = userService.findByEmail(profileDTO.getEmail());
            if (existingEmail != null && !existingEmail.getId().equals(id)) {
                response.put("success", false);
                response.put("message", "邮箱已被使用");
                return ResponseEntity.badRequest().body(response);
            }
            existingUser.setEmail(profileDTO.getEmail());
        }
        
        if (profileDTO.getPhone() != null) {
            // 检查手机号是否已被其他用户使用
            User existingPhone = userService.findByPhone(profileDTO.getPhone());
            if (existingPhone != null && !existingPhone.getId().equals(id)) {
                response.put("success", false);
                response.put("message", "手机号已被使用");
                return ResponseEntity.badRequest().body(response);
            }
            existingUser.setPhone(profileDTO.getPhone());
        }
        
        if (profileDTO.getAvatar() != null) {
            existingUser.setAvatar(profileDTO.getAvatar());
        }
        
        if (profileDTO.getGender() != null) {
            existingUser.setGender(profileDTO.getGender());
        }
        
        if (profileDTO.getBirthday() != null) {
            existingUser.setBirthday(profileDTO.getBirthday());
        }
        
        User updatedUser = userService.update(existingUser);
        UserProfileDTO updatedProfileDTO = userService.toUserProfileDTO(updatedUser);
        
        response.put("success", true);
        response.put("message", "更新成功");
        response.put("data", updatedProfileDTO);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户的评分历史
     */
    @GetMapping("/{id}/ratings")
    public ResponseEntity<Map<String, Object>> getUserRatings(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        User user = userService.findById(id);
        if (user == null) {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
        
        List<Rating> ratings = ratingService.findByUserId(id);
        response.put("success", true);
        response.put("data", ratings);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户的评论历史
     */
    @GetMapping("/{id}/comments")
    public ResponseEntity<Map<String, Object>> getUserComments(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        User user = userService.findById(id);
        if (user == null) {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
        
        List<Comment> comments = commentService.findByUserId(id);
        response.put("success", true);
        response.put("data", comments);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户的收藏列表
     */
    @GetMapping("/{id}/favorites")
    public ResponseEntity<Map<String, Object>> getUserFavorites(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        User user = userService.findById(id);
        if (user == null) {
            response.put("success", false);
            response.put("message", "用户不存在");
            return ResponseEntity.notFound().build();
        }
        
        List<Favorite> favorites = favoriteService.findByUserId(id);
        response.put("success", true);
        response.put("data", favorites);
        return ResponseEntity.ok(response);
    }
}