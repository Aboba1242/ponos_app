package com.example.ponos.service;

import com.example.ponos.entity.User;
import com.example.ponos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Autowired
    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            System.out.println("🔹 loadUserByUsername called with: " + username);
            Optional<User> user = userRepository.findByName(username);
            if (user.isEmpty()) {throw new UsernameNotFoundException(username);}
            return user.get();
    }

}
