package com.demo.user.serviceImpl;

import com.demo.user.model.User;
import com.demo.user.repository.UserRepo;
import com.demo.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    @Override
    public User signUp(User user) {
        return userRepo.save(user);
    }

    @Override
    public List<User> users() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(String userId) {
        return userRepo.findById(userId).orElse(null);
    }

    @Override
    public User updateUserById(String userId, User user) {
        User usr = userRepo.findById(userId).orElse(null);
        if(usr != null){
            usr.setUserName(user.getUserName());
            usr.setEmail(user.getEmail());
            usr.setPhone(user.getPhone());
            return userRepo.save(usr);
        }
        return null;
    }

    @Override
    public boolean deleteUserById(String userId) {
        if(userRepo.existsById(userId)){
            userRepo.deleteById(userId);
            return true;
        }
        return false;
    }
}
