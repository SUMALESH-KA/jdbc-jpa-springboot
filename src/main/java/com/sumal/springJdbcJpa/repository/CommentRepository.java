package com.sumal.springJdbcJpa.repository;

import com.sumal.springJdbcJpa.model.Comments;

import java.util.List;

public interface CommentRepository {
    boolean save(Comments comment);
    List<Comments> findByStoryId(String storyId);
    boolean delete(String id);
}
