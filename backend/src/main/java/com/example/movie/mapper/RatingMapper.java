package com.example.movie.mapper;

import com.example.movie.entity.Rating;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface RatingMapper {

    @Insert("INSERT INTO rating(user_id, movie_id, score) VALUES(#{userId}, #{movieId}, #{score})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Rating rating);

    @Select("SELECT * FROM rating WHERE user_id = #{userId}")
    List<Rating> selectByUserId(Long userId);

    @Select("SELECT * FROM rating WHERE movie_id = #{movieId}")
    List<Rating> selectByMovieId(Long movieId);

    @Select("SELECT * FROM rating")
    List<Rating> selectAll();
}