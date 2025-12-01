package com.example.messageapi.service;

import com.example.messageapi.model.User;
import com.example.messageapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    public User addUser(String name, Integer age) {
        User user = new User();
        user.setName(name);
        user.setAge(age);
        return userRepository.save(user);
    }

    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    public User updateUser(Integer id, String name, Integer age) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            user.get().setName(name);
            user.get().setAge(age);
            return userRepository.save(user.get());
        }
        return null;
    }
}
