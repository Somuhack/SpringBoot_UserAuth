package com.example.UserAuth.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.UserAuth.Entity.User;



@Repository
public interface UserRepositoty extends JpaRepository<User, Long>{
  Optional<User> findByUsername(String username);
    
}