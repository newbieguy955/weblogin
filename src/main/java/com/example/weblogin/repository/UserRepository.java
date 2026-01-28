package com.example.weblogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.weblogin.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}
