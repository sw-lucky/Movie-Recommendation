package com.example.movie.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = "*")
public class FileUploadController {
    
    // 上传文件存储目录
    private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/images/";
    
    // 访问 URL 前缀
    private static final String IMAGE_URL_PREFIX = "http://localhost:10000/api/images/";
    
    /**
     * 上传图片
     */
    @PostMapping("/image")
    public ResponseEntity<Map<String, Object>> uploadImage(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        
        // 检查文件是否为空
        if (file.isEmpty()) {
            response.put("success", false);
            response.put("message", "上传文件不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        // 检查文件类型
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            response.put("success", false);
            response.put("message", "只能上传图片文件");
            return ResponseEntity.badRequest().body(response);
        }
        
        // 检查文件大小（限制 5MB）
        long maxSize = 5 * 1024 * 1024; // 5MB
        if (file.getSize() > maxSize) {
            response.put("success", false);
            response.put("message", "图片大小不能超过 5MB");
            return ResponseEntity.badRequest().body(response);
        }
        
        try {
            // 创建上传目录
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            // 生成文件名（使用时间戳 + UUID 避免重名）
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String filename = timestamp + "_" + UUID.randomUUID() + extension;
            
            // 保存文件
            Path path = Paths.get(UPLOAD_DIR + filename);
            Files.write(path, file.getBytes());
            
            // 返回访问 URL
            String imageUrl = IMAGE_URL_PREFIX + filename;
            
            response.put("success", true);
            response.put("message", "上传成功");
            response.put("data", imageUrl);
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            response.put("success", false);
            response.put("message", "上传失败：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * 从 Base64 上传图片
     */
    @PostMapping("/image/base64")
    public ResponseEntity<Map<String, Object>> uploadImageFromBase64(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        
        String base64Image = request.get("base64");
        if (base64Image == null || base64Image.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "Base64 数据不能为空");
            return ResponseEntity.badRequest().body(response);
        }
        
        try {
            // 解析 Base64 数据（移除 data:image/png;base64, 前缀）
            String base64Data = base64Image;
            if (base64Image.contains(",")) {
                base64Data = base64Image.substring(base64Image.indexOf(",") + 1);
            }
            
            // 解码 Base64
            byte[] imageBytes = java.util.Base64.getDecoder().decode(base64Data);
            
            // 检查文件大小（限制 5MB）
            long maxSize = 5 * 1024 * 1024; // 5MB
            if (imageBytes.length > maxSize) {
                response.put("success", false);
                response.put("message", "图片大小不能超过 5MB");
                return ResponseEntity.badRequest().body(response);
            }
            
            // 创建上传目录
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            
            // 生成文件名
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String filename = timestamp + "_" + UUID.randomUUID() + ".png";
            
            // 保存文件
            Path path = Paths.get(UPLOAD_DIR + filename);
            Files.write(path, imageBytes);
            
            // 返回访问 URL
            String imageUrl = IMAGE_URL_PREFIX + filename;
            
            response.put("success", true);
            response.put("message", "上传成功");
            response.put("data", imageUrl);
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", "Base64 数据格式错误");
            return ResponseEntity.badRequest().body(response);
        } catch (IOException e) {
            response.put("success", false);
            response.put("message", "上传失败：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
