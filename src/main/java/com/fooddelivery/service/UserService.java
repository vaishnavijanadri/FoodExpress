
package com.fooddelivery.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.fooddelivery.entity.User;
import com.fooddelivery.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered!";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        return "Registration successful!";
    }

public String loginUser(String email, String password) {

    User user = userRepository.findByEmail(email).orElse(null);

    if (user == null) {
        return "Email not registered!";
    }

    if (passwordEncoder.matches(password, user.getPassword())) {
        return "Login successful!";
    }

    return "Invalid password!";
}

}
