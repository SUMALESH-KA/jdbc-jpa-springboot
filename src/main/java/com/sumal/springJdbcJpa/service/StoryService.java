package com.sumal.springJdbcJpa.service;

import com.sumal.springJdbcJpa.model.Story;
import com.sumal.springJdbcJpa.repository.StoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoryService {

    private final StoryRepository storyRepository;

    public StoryService(StoryRepository storyRepository) {
        this.storyRepository = storyRepository;
    }

    public boolean createStory(Story story) {
        return storyRepository.save(story);
    }

    public Story getStoryById(String id) {
        return storyRepository.findById(id);
    }

    public List<Story> getAllStories() {
        return storyRepository.findAll();
    }

    public boolean updateStory(Story story , String id) {
        return storyRepository.update(story,id);
    }

    public boolean deleteStory(String id) {
        return storyRepository.delete(id);
    }

    public boolean publishStory(String id) {
        return storyRepository.publish(id);
    }
}
