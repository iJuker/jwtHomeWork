package com.example.homeworkjwt.repository;

import com.example.homeworkjwt.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    UserEntity findByUsername(String username);
    UserEntity findByEmailOrUsername(String email, String username);
}
