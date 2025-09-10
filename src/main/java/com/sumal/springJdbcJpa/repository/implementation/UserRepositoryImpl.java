package com.sumal.springJdbcJpa.repository.implementation;

import com.sumal.springJdbcJpa.model.UserProfile;
import com.sumal.springJdbcJpa.repository.UserRepository;
import com.sumal.springJdbcJpa.repository.rowmapper.UserRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public UserRepositoryImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public boolean save(UserProfile user) {
       try{
           String sql = """
                INSERT INTO users(name, email, password, role, created_at)
                VALUES (:name, :email, :password, :role, :createdAt)
            """;

           MapSqlParameterSource params = new MapSqlParameterSource()
                   .addValue("name", user.getName())
                   .addValue("email", user.getEmail())
                   .addValue("password", user.getPassword())
                   .addValue("role", user.getRole())
                   .addValue("createdAt", LocalDateTime.now());

           namedParameterJdbcTemplate.update(sql, params);
           
           return true;
       }catch (Exception e){
           e.printStackTrace();
       }
       return false;
    }

    @Override
    public UserProfile findByEmailAndPassword(String email , String password){
        try{
            String sql = """
                    SELECT * FROM users WHERE email = :email AND password = :password
                    """;
            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("email", email)
                    .addValue("password", password);
            UserProfile user = namedParameterJdbcTemplate.queryForObject(sql,params, new UserRowMapper());
            return user;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public UserProfile findById(String id) {
        try{
            String sql = """
                    SELECT * FROM users WHERE id = :id
                    """;
            MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("id", UUID.fromString(id));
            UserProfile user = namedParameterJdbcTemplate.queryForObject(sql,params, new UserRowMapper());
            return user;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<UserProfile> findAll() {
        try{
            String sql = """
                    SELECT * FROM users
                    """;
            return namedParameterJdbcTemplate.query(sql, new UserRowMapper());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
