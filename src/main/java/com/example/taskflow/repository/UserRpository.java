package com.example.taskflow.repository;

import com.example.taskflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRpository extends JpaRepository<User, Long> {


    Optional<User> findByEmail(String email);


}
