package com.example.movie.mapper;

import com.example.movie.entity.Comment;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CommentMapper {

    @Insert("INSERT INTO comment(user_id, movie_id, content) VALUES(#{userId}, #{movieId}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Comment comment);

    @Select("SELECT * FROM comment WHERE movie_id = #{movieId} ORDER BY create_time DESC")
    Page<Comment> selectByMovieId(Long movieId);

    @Select("SELECT * FROM comment WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Comment> selectByUserId(Long userId);

    @Select("SELECT * FROM comment")
    List<Comment> selectAll();
}