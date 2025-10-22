package com.example.ponos.service;

import com.example.ponos.entity.User;
import com.example.ponos.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public User getUserByName(String username){
        Optional<User> user = userRepository.findByName(username);
        return user.get();
    }

    public String addUser(User user){
        if (user != null ){

            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("ROLE_USER");
            userRepository.save(user);
            return "User added successfully";

        }

        return "object user is null";

    }

}
