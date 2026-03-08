package com.example.movie.mapper;

import com.example.movie.entity.Genre;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface GenreMapper {
    
    @Select("SELECT * FROM genre ORDER BY id")
    List<Genre> selectAll();
    
    @Select("SELECT * FROM genre WHERE id = #{id}")
    Genre selectById(Integer id);
    
    @Insert("INSERT INTO genre(name) VALUES(#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Genre genre);
}
