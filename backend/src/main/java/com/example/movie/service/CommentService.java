package com.example.movie.service;

import com.example.movie.entity.Comment;
import com.example.movie.mapper.CommentMapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    public Comment save(Comment comment) {
        commentMapper.insert(comment);
        return comment;
    }

    public Page<Comment> findByMovieId(Long movieId, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return commentMapper.selectByMovieId(movieId);
    }

    public List<Comment> findByUserId(Long userId) {
        return commentMapper.selectByUserId(userId);
    }

    public List<Comment> findAll() {
        return commentMapper.selectAll();
    }
}