package com.demo.user.service;

import com.demo.user.model.User;

import java.util.List;

public interface UserService {

    public User signUp(User user);
    public List<User> users();
    public User getUserById(String userId);
    public User updateUserById(String userId, User user);
    public boolean deleteUserById(String userId);

}
