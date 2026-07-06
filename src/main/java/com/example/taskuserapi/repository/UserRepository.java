package com.example.taskuserapi.repository;

import com.example.taskuserapi.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1L, "nguyenvana", "a@example.com", "admin"));
        users.add(new User(2L, "tranthib", "b@example.com", "member"));
        users.add(new User(3L, "levanc", "c@example.com", "member"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(Long id) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }
}