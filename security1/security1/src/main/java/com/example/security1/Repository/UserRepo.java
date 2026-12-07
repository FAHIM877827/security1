package com.example.security1.Repository;

import com.example.security1.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    User findByname(String username);

    User findByName(String username);
}