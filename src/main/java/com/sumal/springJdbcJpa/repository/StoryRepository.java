package com.sumal.springJdbcJpa.repository;

import com.sumal.springJdbcJpa.model.Story;

import java.util.List;

public interface StoryRepository {
    boolean save(Story story);
    Story findById(String id);

    boolean update(Story story, String id);

    boolean delete(String id);

    boolean publish(String id);

    List<Story> findAll();
}
