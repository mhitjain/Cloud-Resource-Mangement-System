package com.project.crms.services.impl;

import com.project.crms.dao.UserDAO;
import com.project.crms.model.Role;
import com.project.crms.model.User;
import com.project.crms.services.UserService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDAO userDAO;

    @Override
    @Transactional
    public void registerUser(User user) {
        userDAO.save(user);
    }

    @Override
    public User getUserById(int id) {
        return userDAO.findById(id);
    }

    @Override
    public User getUserByUsername(String username) {
        return userDAO.findByUsername(username);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    @Override
    public void addUser(String username, String password, int roleId) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        Role role = new Role();
        role.setRoleId(roleId);
        user.setRole(role);
        userDAO.save(user);
    }

    @Override
    public User authenticate(String username, String password) {
        return userDAO.findByUsernameAndPassword(username, password);
    }

    @Override
    public void deleteUser(String username) {
        userDAO.deleteByUsername(username);
    }
}