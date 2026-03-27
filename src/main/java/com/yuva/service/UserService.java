package com.yuva.service;

import com.yuva.model.User;
import com.yuva.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // REGISTER USER
    public void registerUser(User user) {

        if(user.getName() == null){
            throw new RuntimeException("Name required");
        }

        repository.save(user); // SAVE IN DB
    }

    // LOGIN
    public String login(String email, String password) {

        List<User> users = repository.findAll();

        for(User u : users){
            if(u.getEmail().equals(email) && u.getPassword().equals(password)){
                return "Login Successful";
            }
        }

        throw new RuntimeException("Invalid Credentials");
    }

    public List<User> getAllUsers(){
        return repository.findAll();
    }
}