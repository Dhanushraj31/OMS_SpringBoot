package com.demo.user.controller;

import com.demo.user.model.User;
import com.demo.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<User> signUp(@RequestBody User user){
        User usr = userService.signUp(user);
        return ResponseEntity.status(201).body(usr);
    }

    @GetMapping("/get/users")
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> users = userService.users();
        return ResponseEntity.status(200).body(users);
    }

    @GetMapping("/get/user/{userId}")
    public ResponseEntity<User> getOrderById(@PathVariable String userId){
        User user = userService.getUserById(userId);
        return ResponseEntity.status(200).body(user);
    }

    @PutMapping("/update/user/{userId}")
    public ResponseEntity<User> updateUserById(@PathVariable String userId, @RequestBody User user){
        User usr = userService.updateUserById(userId, user);
        return ResponseEntity.status(200).body(usr);
    }

    @DeleteMapping("/delete/user/{userId}")
    public ResponseEntity<String> deleteById(@PathVariable String userId){
        boolean del = userService.deleteUserById(userId);
        if(del){
            return ResponseEntity.status(200).body("User with ID " + userId + " removed successfully");
        }
        else{
            return ResponseEntity.status(404).body("User with Id" + userId + " not found");
        }
    }
}
