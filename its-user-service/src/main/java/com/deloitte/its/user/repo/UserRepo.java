package com.deloitte.its.user.repo;
 
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.its.user.entity.User;
 
public interface UserRepo extends JpaRepository<User, Integer> {
 
    Optional<User> findByEmail(String email);

    Optional<User> findByNameIgnoreCase(String name);
 
    boolean existsByEmail(String email);
}