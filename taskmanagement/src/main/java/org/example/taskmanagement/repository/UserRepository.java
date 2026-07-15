package org.example.taskmanagement.repository;

import org.example.taskmanagement.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public UserRepository() {

        users.add(new User(1, "admin", "admin@gmail.com", "ADMIN"));
        users.add(new User(2, "john", "john@gmail.com", "USER"));
        users.add(new User(3, "alice", "alice@gmail.com", "USER"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {

        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }

        return null;
    }
}