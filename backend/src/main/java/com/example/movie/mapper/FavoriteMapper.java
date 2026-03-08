package com.example.movie.mapper;

import com.example.movie.entity.Favorite;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface FavoriteMapper {

    @Insert("INSERT INTO favorite(user_id, movie_id) VALUES(#{userId}, #{movieId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Favorite favorite);

    @Select("SELECT * FROM favorite WHERE user_id = #{userId}")
    List<Favorite> selectByUserId(Long userId);

    @Select("SELECT * FROM favorite WHERE user_id = #{userId} AND movie_id = #{movieId}")
    Favorite selectByUserIdAndMovieId(@Param("userId") Long userId, @Param("movieId") Long movieId);

    @Delete("DELETE FROM favorite WHERE user_id = #{userId} AND movie_id = #{movieId}")
    int deleteByUserIdAndMovieId(@Param("userId") Long userId, @Param("movieId") Long movieId);

    @Select("SELECT COUNT(*) FROM favorite WHERE user_id = #{userId}")
    int countByUserId(Long userId);
}
