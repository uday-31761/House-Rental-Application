package com.housemaker.houserender.repository;

import com.housemaker.houserender.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    User findByEmail(String email);

    // Additional methods can be added as required
}
