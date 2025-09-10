package com.sumal.springJdbcJpa.repository.rowmapper;

import com.sumal.springJdbcJpa.model.Comments;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class CommentRowMapper implements RowMapper<Comments> {
    @Override
    public Comments mapRow(ResultSet rs, int rowNum) throws SQLException {
        Comments comment = new Comments();
        comment.setId(UUID.fromString(rs.getString("id")));
        comment.setStoryId(UUID.fromString(rs.getString("story_id")));
        comment.setComment(rs.getString("comment"));
        comment.setCommentedBy(UUID.fromString(rs.getString("commented_by")));
        comment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return comment;
    }
}

