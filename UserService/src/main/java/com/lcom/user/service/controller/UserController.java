package com.lcom.user.service.controller;


import com.lcom.user.service.entities.User;
import com.lcom.user.service.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    // create
    @PostMapping
    public ResponseEntity<User>creatUser(@RequestBody User user){
        User user1=userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    // single User
    @GetMapping("/{userId}")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId){
       User user= userService.getUser(userId);
       return ResponseEntity.status(HttpStatus.OK).body(user);

    }

    // all user get
    @GetMapping
    public ResponseEntity<List<User>> getAllUser(){
       List<User> allUser = userService.getAllUser();
       return ResponseEntity.status(HttpStatus.OK).body(allUser);

    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(
            @RequestBody User user,
            @PathVariable String userId) {

        User updatedUser = userService.updateUser(user, userId);

        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(
            @PathVariable String userId) {

        userService.deleteUser(userId);

        return ResponseEntity.ok("User deleted successfully");
    }
}
