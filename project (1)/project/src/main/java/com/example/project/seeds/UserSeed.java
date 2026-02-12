package com.example.project.seeds;

import com.example.project.entity.User;
import com.example.project.enums.Role;
import com.example.project.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



@Component
public class UserSeed implements CommandLineRunner {

    private final UserRepository userRepository;

    public UserSeed(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            return;
        }
        userRepository.saveAll(List.of(
                new User(null, "alice", "alice@example.com", LocalDateTime.now(),Role.valueOf("ROLE_USER"), "something", new ArrayList<>()),
                new User(null, "bob", "bob@example.com", LocalDateTime.now(),Role.valueOf("ROLE_USER"), "something", new ArrayList<>()),
                new User(null, "charlie", "charlie@example.com", LocalDateTime.now(),Role.valueOf("ROLE_USER"), "something", new ArrayList<>())
        ));

    }
}
