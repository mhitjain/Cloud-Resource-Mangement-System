package com.project.crms.services;

import com.project.crms.model.User;
import java.util.List;

public interface UserService {
    void registerUser(User user);
    User getUserById(int id);
    User getUserByUsername(String username);
    List<User> getAllUsers();
    void addUser(String username, String password, int roleId);
    User authenticate(String username, String password);
    void deleteUser(String username);
}