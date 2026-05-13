package com.harsh.springboot_practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    @Autowired
   private UserRepository userRepository;

    @GetMapping("/user")
    public List<User> getListUser(){
        return userRepository.findAll();
    }

    @GetMapping("/user/{id}")
    public User getById(@PathVariable int id){
        return userRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/user/{id}")
    public String deleteById(@PathVariable int id){
        userRepository.deleteById(id);
        return "deleted";
    }
    @PostMapping("/user")
    public User createUser(@RequestBody User user) {
       return userRepository.save(user);
    }
}
