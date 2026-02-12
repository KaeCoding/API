package com.example.project.service;

import com.example.project.enums.Role;
import com.example.project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.project.entity.User;

import java.util.Optional;
@RequiredArgsConstructor
@Service

public class UserServiceImpl implements UserService{

        private final UserRepository userRepository;
        private final PasswordEncoder encoder;
        public User register(String email,String password, String username){
            User u=new User();
            u.setEmail(email);
            u.setPassword(encoder.encode(password));
            u.setRole(Role.ROLE_USER);
            u.setUsername(username);
            return userRepository.save(u);
        }
        public User authenticate(String email,String password, String username){
            return userRepository.findByEmail(email)
                    .filter(u->encoder.matches(password,u.getPassword()))
                    .orElse(null);
        }

        public Optional<User> findByEmail(String email) {
            return userRepository.findByEmail(email);
        }
    }


