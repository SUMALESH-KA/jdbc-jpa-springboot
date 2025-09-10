package com.sumal.springJdbcJpa.controller;

import com.sumal.springJdbcJpa.model.Story;
import com.sumal.springJdbcJpa.service.StoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stories")
public class StoryController {

    private final StoryService storyService;
    public StoryController(StoryService storyService) {
        this.storyService = storyService;
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Story story) {
        return storyService.createStory(story) ?
                ResponseEntity.ok("Story created") :
                ResponseEntity.badRequest().body("Failed to create story");
    }

    @GetMapping
    public ResponseEntity<List<Story>> getAll() {
        return ResponseEntity.ok(storyService.getAllStories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Story> getById(@PathVariable String id) {
        Story story = storyService.getStoryById(id);
        return (story != null) ? ResponseEntity.ok(story) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable String id, @RequestBody Story story) {
        return storyService.updateStory(story,id) ?
                ResponseEntity.ok("Story updated") :
                ResponseEntity.badRequest().body("Failed to update story");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        return storyService.deleteStory(id) ?
                ResponseEntity.ok("Story deleted") :
                ResponseEntity.badRequest().body("Failed to delete story");
    }

    @PutMapping("/{id}/publish")
    public ResponseEntity<String> publish(@PathVariable String id) {
        return storyService.publishStory(id) ?
                ResponseEntity.ok("Story published") :
                ResponseEntity.badRequest().body("Failed to publish story");
    }
}
