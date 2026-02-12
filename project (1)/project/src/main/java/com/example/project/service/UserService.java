package com.example.project.service;

import com.example.project.entity.User;

import java.util.Optional;

public interface UserService {
    Optional<User> findByEmail(String email);

}
