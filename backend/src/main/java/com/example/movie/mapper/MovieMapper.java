package com.example.movie.mapper;

import com.example.movie.entity.Movie;
import com.example.movie.dto.MovieQueryDTO;
import org.apache.ibatis.annotations.*;
import com.github.pagehelper.Page;
import java.util.List;

@Mapper
public interface MovieMapper {
    
    @Select("SELECT * FROM movie WHERE id = #{id}")
    Movie selectById(Long id);
    
    @Select("SELECT * FROM movie WHERE title LIKE CONCAT('%', #{title}, '%')")
    Page<Movie> selectByTitle(String title);
    
    @Select("SELECT * FROM movie WHERE director LIKE CONCAT('%', #{director}, '%')")
    Page<Movie> selectByDirector(String director);
    
    @Select("SELECT m.*, COALESCE(AVG(r.score), 0) as rating, COUNT(r.id) as rating_count " +
            "FROM movie m LEFT JOIN rating r ON m.id = r.movie_id " +
            "GROUP BY m.id ORDER BY rating DESC LIMIT 10")
    List<Movie> selectTopRatedMovies();
    
    @Select("SELECT * FROM movie ORDER BY create_time DESC LIMIT 10")
    List<Movie> selectLatestMovies();
    
    @Select("SELECT m.* FROM movie m JOIN movie_genre mg ON m.id = mg.movie_id " +
            "WHERE mg.genre_id = #{genreId}")
    Page<Movie> selectByGenreId(Integer genreId);
    
    // 复杂查询方法
    @Select({
        "<script>",
        "SELECT DISTINCT m.id, m.title, m.original_title, m.poster, m.director, m.actors, m.description,",
        "m.release_date, m.country, m.language, m.duration, m.rating, m.rating_count, m.create_time, m.update_time,",
        "COALESCE(AVG(r.score), 0) as avg_rating, COUNT(r.id) as actual_rating_count",
        "FROM movie m",
        "LEFT JOIN rating r ON m.id = r.movie_id",
        "LEFT JOIN movie_genre mg ON m.id = mg.movie_id",
        "<where>",
        "  <if test='title != null and title != \"\"'>",
        "    AND m.title LIKE CONCAT('%', #{title}, '%')",
        "  </if>",
        "  <if test='director != null and director != \"\"'>",
        "    AND m.director LIKE CONCAT('%', #{director}, '%')",
        "  </if>",
        "  <if test='actor != null and actor != \"\"'>",
        "    AND m.actors LIKE CONCAT('%', #{actor}, '%')",
        "  </if>",
        "  <if test='genreId != null'>",
        "    AND mg.genre_id = #{genreId}",
        "  </if>",
        "  <if test='country != null and country != \"\"'>",
        "    AND m.country = #{country}",
        "  </if>",
        "  <if test='language != null and language != \"\"'>",
        "    AND m.language = #{language}",
        "  </if>",
        "  <if test='startYear != null'>",
        "    AND YEAR(m.release_date) &gt;= #{startYear}",
        "  </if>",
        "  <if test='endYear != null'>",
        "    AND YEAR(m.release_date) &lt;= #{endYear}",
        "  </if>",
        "  <if test='minRating != null'>",
        "    AND (SELECT COALESCE(AVG(score), 0) FROM rating WHERE movie_id = m.id) &gt;= #{minRating}",
        "  </if>",
        "  <if test='maxRating != null'>",
        "    AND (SELECT COALESCE(AVG(score), 0) FROM rating WHERE movie_id = m.id) &lt;= #{maxRating}",
        "  </if>",
        "</where>",
        "GROUP BY m.id",
        "ORDER BY ",
        "  <choose>",
        "    <when test='sortBy == \"releaseDate\"'>",
        "      m.release_date",
        "    </when>",
        "    <when test='sortBy == \"rating\"'>",
        "      avg_rating",
        "    </when>",
        "    <when test='sortBy == \"title\"'>",
        "      m.title",
        "    </when>",
        "    <otherwise>",
        "      m.create_time",
        "    </otherwise>",
        "  </choose>",
        "  ${sortOrder}",
        "</script>"
    })
    Page<Movie> selectByCondition(MovieQueryDTO queryDTO);
    
    @Select("SELECT AVG(score) FROM rating WHERE movie_id = #{movieId}")
    Double getAverageRatingByMovieId(Long movieId);
    
    @Select("SELECT COUNT(*) FROM rating WHERE movie_id = #{movieId}")
    Long getRatingCountByMovieId(Long movieId);
    
    @Insert("INSERT INTO movie(title, original_title, poster, director, actors, " +
            "description, release_date, country, language, duration, rating, rating_count) " +
            "VALUES(#{title}, #{originalTitle}, #{poster}, #{director}, #{actors}, " +
            "#{description}, #{releaseDate}, #{country}, #{language}, #{duration}, #{rating}, #{ratingCount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Movie movie);
    
    @Update("UPDATE movie SET title=#{title}, original_title=#{originalTitle}, poster=#{poster}, " +
            "director=#{director}, actors=#{actors}, description=#{description}, " +
            "release_date=#{releaseDate}, country=#{country}, language=#{language}, " +
            "duration=#{duration}, rating=#{rating}, rating_count=#{ratingCount}, " +
            "update_time=NOW() WHERE id=#{id}")
    int update(Movie movie);
    
    @Delete("DELETE FROM movie WHERE id = #{id}")
    int deleteById(Long id);
    
    @Select("SELECT * FROM movie")
    Page<Movie> selectAll();
}