package com.lcom.user.service.services;

import com.lcom.user.service.entities.User;

import java.util.List;

public interface UserService {

    // user Operations

    //create
    User saveUser(User user);

    // get all user
    List<User>getAllUser();

    // get single user of given userId
    User getUser(String userId);

    // To Do : delete
    // To Do : update

    User updateUser(User user, String userId);

    void deleteUser(String userId);
}
