package com.example.movie.mapper;

import com.example.movie.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {
    
    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Long id);
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(String username);
    
    @Select("SELECT * FROM user WHERE email = #{email}")
    User selectByEmail(String email);
    
    @Select("SELECT * FROM user WHERE phone = #{phone}")
    User selectByPhone(String phone);
    
    @Select("SELECT COUNT(*) FROM user WHERE username = #{username}")
    int countByUsername(String username);
    
    @Select("SELECT COUNT(*) FROM user WHERE email = #{email}")
    int countByEmail(String email);
    
    @Select("SELECT COUNT(*) FROM user WHERE phone = #{phone}")
    int countByPhone(String phone);
    
    @Insert("INSERT INTO user(username, password, email, phone, avatar, gender, birthday, status) " +
            "VALUES(#{username}, #{password}, #{email}, #{phone}, #{avatar}, #{gender}, #{birthday}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    
    @Update("UPDATE user SET username=#{username}, password=#{password}, email=#{email}, " +
            "phone=#{phone}, avatar=#{avatar}, gender=#{gender}, birthday=#{birthday}, " +
            "status=#{status}, update_time=NOW() WHERE id=#{id}")
    int update(User user);
    
    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);
    
    @Select("SELECT * FROM user")
    List<User> selectAll();
}