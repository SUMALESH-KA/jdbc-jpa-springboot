package com.sumal.springJdbcJpa.repository;

import com.sumal.springJdbcJpa.model.UserProfile;

import java.util.List;

public interface UserRepository {

    public boolean save(UserProfile user);

    UserProfile findByEmailAndPassword(String email, String password);

    List<UserProfile> findAll();

    UserProfile findById(String id);
}
