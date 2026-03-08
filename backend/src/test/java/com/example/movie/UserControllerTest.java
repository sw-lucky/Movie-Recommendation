package com.example.movie;

import com.example.movie.dto.UserProfileDTO;
import com.example.movie.entity.Comment;
import com.example.movie.entity.Favorite;
import com.example.movie.entity.Rating;
import com.example.movie.entity.User;
import com.example.movie.service.CommentService;
import com.example.movie.service.FavoriteService;
import com.example.movie.service.RatingService;
import com.example.movie.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserControllerTest {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private CommentService commentService;
    
    @Autowired
    private RatingService ratingService;
    
    @Autowired
    private FavoriteService favoriteService;
    
    @Test
    public void testGetUserProfile() {
        // 创建一个测试用户
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password123");
        user.setEmail("test@example.com");
        user.setPhone("12345678901");
        user.setAvatar("/avatar.png");
        user.setGender(1);
        user.setBirthday(LocalDateTime.now().minusYears(20));
        
        userService.save(user);
        
        // 获取用户信息
        UserProfileDTO profileDTO = userService.toUserProfileDTO(user);
        assertNotNull(profileDTO);
        assertEquals("testuser", profileDTO.getUsername());
        assertEquals("test@example.com", profileDTO.getEmail());
        
        // 清理测试数据
        userService.deleteById(user.getId());
    }
    
    @Test
    public void testUpdateUserProfile() {
        // 创建测试用户
        User user = new User();
        user.setUsername("updateuser");
        user.setPassword("password123");
        user.setEmail("update@example.com");
        
        userService.save(user);
        
        // 更新用户信息
        UserProfileDTO updateDTO = new UserProfileDTO();
        updateDTO.setPhone("13800138000");
        updateDTO.setAvatar("/new-avatar.png");
        updateDTO.setGender(2);
        
        User updatedUser = userService.update(user);
        assertNotNull(updatedUser);
        
        // 清理测试数据
        userService.deleteById(user.getId());
    }
    
    @Test
    public void testGetUserRatings() {
        // 创建测试用户和评分
        User user = new User();
        user.setUsername("ratinguser");
        user.setPassword("password123");
        userService.save(user);
        
        Rating rating = new Rating();
        rating.setUserId(user.getId());
        rating.setMovieId(1L);
        rating.setScore(5);
        ratingService.save(rating);
        
        // 获取用户评分历史
        List<Rating> ratings = ratingService.findByUserId(user.getId());
        assertNotNull(ratings);
        assertFalse(ratings.isEmpty());
        assertEquals(1, ratings.size());
        
        // 清理测试数据
        userService.deleteById(user.getId());
    }
    
    @Test
    public void testGetUserComments() {
        // 创建测试用户和评论
        User user = new User();
        user.setUsername("commentuser");
        user.setPassword("password123");
        userService.save(user);
        
        Comment comment = new Comment();
        comment.setUserId(user.getId());
        comment.setMovieId(1L);
        comment.setContent("这是一条测试评论");
        commentService.save(comment);
        
        // 获取用户评论历史
        List<Comment> comments = commentService.findByUserId(user.getId());
        assertNotNull(comments);
        assertFalse(comments.isEmpty());
        assertEquals(1, comments.size());
        
        // 清理测试数据
        userService.deleteById(user.getId());
    }
    
    @Test
    public void testGetUserFavorites() {
        // 创建测试用户和收藏
        User user = new User();
        user.setUsername("favoriteuser");
        user.setPassword("password123");
        userService.save(user);
        
        Favorite favorite = new Favorite();
        favorite.setUserId(user.getId());
        favorite.setMovieId(1L);
        favoriteService.addFavorite(user.getId(), 1L);
        
        // 获取用户收藏列表
        List<Favorite> favorites = favoriteService.findByUserId(user.getId());
        assertNotNull(favorites);
        assertFalse(favorites.isEmpty());
        assertEquals(1, favorites.size());
        
        // 清理测试数据
        userService.deleteById(user.getId());
    }
}
