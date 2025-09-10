package com.sumal.springJdbcJpa.repository.implementation;

import com.sumal.springJdbcJpa.model.Comments;
import com.sumal.springJdbcJpa.repository.CommentRepository;
import com.sumal.springJdbcJpa.repository.rowmapper.CommentRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public class CommentRepositoryImpl implements CommentRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public CommentRepositoryImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public boolean save(Comments comment) {
        try {
            String sql = """
                INSERT INTO comments(story_id, comment, created_at , commented_by)
                VALUES (:storyId, :comment, :createdAt, :commentedBy)
            """;

            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("storyId", comment.getStoryId())
                    .addValue("comment", comment.getComment())
                    .addValue("commentedBy", comment.getCommentedBy())
                    .addValue("createdAt", LocalDateTime.now());

            int rowsAffected = namedParameterJdbcTemplate.update(sql, params);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Comments> findByStoryId(String storyId) {
        try {
            String sql = "SELECT * FROM comments WHERE story_id = :storyId";

            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("storyId", UUID.fromString(storyId));

            List<Comments> comments = namedParameterJdbcTemplate.query(sql, params, new CommentRowMapper());
            return comments.isEmpty() ? null : comments;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean delete(String id) {
        try {
            String sql = "DELETE FROM comments WHERE id = :id";

            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("id", UUID.fromString(id));

            int rowsAffected = namedParameterJdbcTemplate.update(sql, params);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
