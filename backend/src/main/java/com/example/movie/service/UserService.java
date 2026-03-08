package com.example.movie.service;

import com.example.movie.dto.ChangePasswordRequest;
import com.example.movie.dto.LoginRequest;
import com.example.movie.dto.LoginResponse;
import com.example.movie.dto.RegisterRequest;
import com.example.movie.dto.UserProfileDTO;
import com.example.movie.entity.User;
import com.example.movie.mapper.UserMapper;
import com.example.movie.util.JwtUtil;
import com.example.movie.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public User save(User user) {
        // 密码加密
        user.setPassword(PasswordUtil.encodePassword(user.getPassword()));
        userMapper.insert(user);
        return user;
    }
    
    public LoginResponse login(LoginRequest loginRequest) {
        String identifier = loginRequest.getIdentifier();
        String password = loginRequest.getPassword();
        
        User user = findUserByIdentifier(identifier);
        
        if (user != null && PasswordUtil.matches(password, user.getPassword())) {
            String token = jwtUtil.generateToken(user.getUsername());
            LoginResponse response = new LoginResponse();
            response.setToken(token);
            response.setUserId(user.getId());
            response.setUsername(user.getUsername());
            response.setEmail(user.getEmail());
            response.setPhone(user.getPhone());
            response.setAvatar(user.getAvatar());
            return response;
        }
        
        return null;
    }
    
    public User register(RegisterRequest registerRequest) {
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword());
        // 空字符串转为 null，避免数据库唯一约束冲突
        user.setEmail(registerRequest.getEmail() != null && !registerRequest.getEmail().trim().isEmpty() ? registerRequest.getEmail() : null);
        user.setPhone(registerRequest.getPhone() != null && !registerRequest.getPhone().trim().isEmpty() ? registerRequest.getPhone() : null);
        
        return save(user);
    }
    
    public boolean changePassword(Long userId, ChangePasswordRequest changePasswordRequest) {
        User user = findById(userId);
        if (user == null) {
            return false;
        }
        
        // 验证旧密码
        if (!PasswordUtil.matches(changePasswordRequest.getOldPassword(), user.getPassword())) {
            return false;
        }
        
        // 更新密码
        user.setPassword(PasswordUtil.encodePassword(changePasswordRequest.getNewPassword()));
        userMapper.update(user);
        return true;
    }
    
    private User findUserByIdentifier(String identifier) {
        // 根据标识符查找用户（用户名、邮箱或手机号）
        User user = userMapper.selectByUsername(identifier);
        if (user != null) return user;
        
        user = userMapper.selectByEmail(identifier);
        if (user != null) return user;
        
        user = userMapper.selectByPhone(identifier);
        return user;
    }
    
    public User findById(Long id) {
        return userMapper.selectById(id);
    }
    
    public User findByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
    
    public User findByEmail(String email) {
        return userMapper.selectByEmail(email);
    }
    
    public User findByPhone(String phone) {
        return userMapper.selectByPhone(phone);
    }
    
    public List<User> findAll() {
        return userMapper.selectAll();
    }
    
    public boolean existsByUsername(String username) {
        return userMapper.countByUsername(username) > 0;
    }
    
    public boolean existsByEmail(String email) {
        return userMapper.countByEmail(email) > 0;
    }
    
    public boolean existsByPhone(String phone) {
        return userMapper.countByPhone(phone) > 0;
    }
    
    public void deleteById(Long id) {
        userMapper.deleteById(id);
    }
    
    public User update(User user) {
        userMapper.update(user);
        return user;
    }
    
    /**
     * 将 User 转换为 UserProfileDTO（不包含敏感信息）
     */
    public UserProfileDTO toUserProfileDTO(User user) {
        if (user == null) {
            return null;
        }
        
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setAvatar(user.getAvatar());
        dto.setGender(user.getGender());
        dto.setBirthday(user.getBirthday());
        dto.setCreateTime(user.getCreateTime());
        
        return dto;
    }
}