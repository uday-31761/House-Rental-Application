package com.housemaker.houserender.controller;

import com.housemaker.houserender.model.House;
import com.housemaker.houserender.model.User;
import com.housemaker.houserender.repository.HouseRepository;
import com.housemaker.houserender.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "*")
public class AdminController {

    private final UserRepository userRepository;
    private final HouseRepository houseRepository;

    public AdminController(UserRepository userRepository,
                           HouseRepository houseRepository) {
        this.userRepository = userRepository;
        this.houseRepository = houseRepository;
    }

    // Get all users
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    // Get all houses
    @GetMapping("/houses")
    public ResponseEntity<List<House>> getAllHouses() {
        return ResponseEntity.ok(houseRepository.findAll());
    }

    // Delete user
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    // Delete house
    @DeleteMapping("/houses/{id}")
    public ResponseEntity<String> deleteHouse(@PathVariable Long id) {
        houseRepository.deleteById(id);
        return ResponseEntity.ok("House deleted successfully");
    }
}
