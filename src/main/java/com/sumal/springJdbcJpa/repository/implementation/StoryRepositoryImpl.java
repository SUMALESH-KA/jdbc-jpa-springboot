package com.sumal.springJdbcJpa.repository.implementation;

import com.sumal.springJdbcJpa.model.Story;
import com.sumal.springJdbcJpa.repository.StoryRepository;
import com.sumal.springJdbcJpa.repository.rowmapper.StoryRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public class StoryRepositoryImpl implements StoryRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public StoryRepositoryImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public boolean save(Story story) {
        try {
            String sql = """
                INSERT INTO stories(title, body, uploaded_by, created_at)
                VALUES (:title, :body, :uploadedby, :createdAt)
            """;

            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("title", story.getTitle())
                    .addValue("body", story.getBody())
//                    .addValue("status", story.getStatus())
                    .addValue("uploadedby", UUID.fromString(story.getUploadedBy()))
                    .addValue("createdAt", LocalDateTime.now());

            namedParameterJdbcTemplate.update(sql, params);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Story findById(String id) {
        try {
            String sql = "SELECT * FROM stories WHERE id = :id";
            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("id",  UUID.fromString(id));
            return namedParameterJdbcTemplate.queryForObject(sql, params, new StoryRowMapper());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(Story story, String id) {
        try {
            String sql = """
                UPDATE stories
                SET title = :title,
                    body = :body
                WHERE id = :id
            """;

            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("id", UUID.fromString(String.valueOf(id)))
                    .addValue("title", story.getTitle())
                    .addValue("body", story.getBody());

            int rowsAffected = namedParameterJdbcTemplate.update(sql, params);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(String id) {
        try {
            String sql = "DELETE FROM stories WHERE id = :id";
            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("id", UUID.fromString(id));

            int rowsAffected = namedParameterJdbcTemplate.update(sql, params);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean publish(String id) {
        try {
            String sql = "UPDATE stories SET status = 'published' WHERE id = :id";
            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("id", UUID.fromString(id));

            int rowsAffected = namedParameterJdbcTemplate.update(sql, params);
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Story> findAll() {
        try {
            String sql = "SELECT * FROM stories";
            return namedParameterJdbcTemplate.query(sql, new StoryRowMapper());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return List.of();
    }
}
