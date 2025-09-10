package com.sumal.springJdbcJpa.controller;

import com.sumal.springJdbcJpa.model.Comments;
import com.sumal.springJdbcJpa.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class CommentController {

    private final CommentService commentService;
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/stories/{storyId}/comments")
    public ResponseEntity<String> addComment(@PathVariable String storyId, @RequestBody Comments comment) {
        comment.setStoryId(UUID.fromString(storyId));
        return commentService.addComment(comment) ?
                ResponseEntity.ok("Comment added") :
                ResponseEntity.badRequest().body("Failed to add comment");
    }

    @GetMapping("/stories/{storyId}/comments")
    public ResponseEntity<List<Comments>> getComments(@PathVariable String storyId) {
        return ResponseEntity.ok(commentService.getCommentsByStoryId(storyId));
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        return commentService.deleteComment(id) ?
                ResponseEntity.ok("Comment deleted") :
                ResponseEntity.badRequest().body("Failed to delete comment");
    }
}