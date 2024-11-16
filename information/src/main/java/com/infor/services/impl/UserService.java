package com.infor.services.impl;

import com.infor.models.User;
import com.infor.repositories.UserRepository;
import com.infor.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static com.infor.repositories.UserRepository.Specs.*;

@Service
public class UserService implements IUserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    @Transactional
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(int id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByPhone(String phone) {
        return userRepository.findOne(byPhone(phone));
    }

    @Override
    public Optional<User> getUserByAccountId(int account_id) {
        return userRepository.findOne(byAccountId(account_id));
    }

    @Override
    public User changeUser(User user) {
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public void deleteUser(int id) {
        userRepository.delete(userRepository.findById(id).get());
    }
}
