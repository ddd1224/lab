package com.example.lab.service;

import com.example.lab.entity.User;
import com.example.lab.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User getById(Long id) {
        return userMapper.findById(id);
    }

    public List<User> list() {
        return userMapper.findAll();
    }

    public User create(User user) {
        userMapper.insert(user);
        return user;
    }

    public void update(Long id, User user) {
        user.setId(id);
        userMapper.update(user);
    }

    public void delete(Long id) {
        userMapper.deleteById(id);
    }
}