package com.example.movie.dto;

import lombok.Data;

@Data
public class MovieQueryDTO {
    // 分页参数
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    
    // 查询条件
    private String title;           // 电影名称搜索
    private String director;        // 导演搜索
    private String actor;           // 演员搜索
    private Integer genreId;        // 类型ID筛选
    private String country;         // 国家筛选
    private String language;        // 语言筛选
    
    // 时间范围筛选
    private Integer startYear;      // 开始年份
    private Integer endYear;        // 结束年份
    
    // 评分筛选
    private Double minRating;       // 最低评分
    private Double maxRating;       // 最高评分
    
    // 排序参数
    private String sortBy = "createTime";  // 排序字段: createTime, releaseDate, rating, title
    private String sortOrder = "DESC";     // 排序方式: ASC, DESC
}