package com.project.crms.dao;

import com.project.crms.model.User;
import java.util.List;

public interface UserDAO {
    void save(User user); // Create
    User findById(int id); // Read by ID
    User findByUsername(String username); // Read by Username
    List<User> findAll(); // Read all users
    void update(User user); // Update
    void deleteByUsername(String username); // Delete by Username
    User findByUsernameAndPassword(String username, String password);

}
