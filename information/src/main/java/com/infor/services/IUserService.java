package com.infor.services;

import com.infor.models.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface IUserService {
    //create
    User createUser(User user);
    //read
    Optional<User> getUserById(int id);
    Optional<User> getUserByPhone(String phone);
    Optional<User> getUserByAccountId(int account_id);
    //update
    User changeUser(User user);
    //delete
    void deleteUser(int id);
}
