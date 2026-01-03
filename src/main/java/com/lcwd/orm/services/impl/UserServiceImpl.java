package com.lcwd.orm.services.impl;

import com.lcwd.orm.entities.User;
import com.lcwd.orm.repositories.UserRepository;
import com.lcwd.orm.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl  implements UserService {

    Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {
       User  savedUser =  userRepository.save(user);
       logger.info("User saved : {}", savedUser.getId());

        return savedUser;
    }

    @Override
    public User updateUser(User user, int userId) {
//        1 : fetch the old user from database
        User oldUser = userRepository.findById(userId).orElseThrow(()->new RuntimeException("user with given id is not found"));
        oldUser.setName(user.getName());
        oldUser.setCity(user.getCity());
        oldUser.setAge(user.getAge());

//        2 : update the user
        User user2 = userRepository.save(oldUser);
        return user2;
    }

    @Override
    public void deleteUser(int userId) {
       User user =  userRepository.findById(userId).orElseThrow(()->new RuntimeException("user not found with given id"));
        userRepository.delete(user);
        logger.info("user deleted");

    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users;
    }

    @Override
    public User getUser(int userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        User user = userOptional.orElseThrow(()->new RuntimeException("user given with id not found"));
        return user;
    }
}
