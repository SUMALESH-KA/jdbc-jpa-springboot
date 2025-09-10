package com.sumal.springJdbcJpa.service;


import com.sumal.springJdbcJpa.model.Comments;
import com.sumal.springJdbcJpa.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public boolean addComment(Comments comment) {
        return commentRepository.save(comment);
    }

    public List<Comments> getCommentsByStoryId(String storyId) {
        return commentRepository.findByStoryId(storyId);
    }

    public boolean deleteComment(String id) {
        return commentRepository.delete(id);
    }
}