package com.sumal.springJdbcJpa.repository.rowmapper;

import com.sumal.springJdbcJpa.model.Story;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class StoryRowMapper implements RowMapper<Story> {

    @Override
    public Story mapRow(ResultSet rs, int rowNum) throws SQLException {
        Story story = new Story();
        story.setId(rs.getObject("id", UUID.class));
        story.setTitle(rs.getString("title"));
        story.setBody(rs.getString("body"));
        story.setStatus(rs.getString("status"));
        story.setUploadedBy(rs.getString("uploaded_by"));
        story.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return story;
    }
}
