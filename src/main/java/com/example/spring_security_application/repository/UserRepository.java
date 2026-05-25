package com.example.spring_security_application.repository;

import com.example.spring_security_application.model.UserList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserList, Integer> {

    public UserList findUserByUsername(String username);
}
