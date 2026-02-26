package com.housemaker.houserender.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.housemaker.houserender.dto.HouseResponseDTO;
import com.housemaker.houserender.model.House;
import com.housemaker.houserender.model.User;
import com.housemaker.houserender.repository.UserRepository;
import com.housemaker.houserender.service.HouseService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/houses")
@CrossOrigin("*")
public class HouseController {

    private final HouseService houseService;
    private final UserRepository userRepository;

    public HouseController(HouseService houseService,
                           UserRepository userRepository) {
        this.houseService = houseService;
        this.userRepository = userRepository;
    }

    // ===============================
    // GET ALL HOUSES
    // ===============================
    @GetMapping
    public ResponseEntity<List<HouseResponseDTO>> getAllHouses() {
        return ResponseEntity.ok(houseService.findAllHouses());
    }

    // ===============================
    // CREATE HOUSE (OWNER ONLY)
    // ===============================
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<House> createHouse(
            @RequestPart("house") String houseJson,
            @RequestPart("video") MultipartFile videoFile
    ) throws IOException {

        // Convert JSON string to House object
        ObjectMapper mapper = new ObjectMapper();
        House house = mapper.readValue(houseJson, House.class);

        // Get logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        User owner = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Set owner
        house.setOwner(owner);

        // Save house
        House savedHouse = houseService.saveHouse(house, videoFile);

        return ResponseEntity.ok(savedHouse);
    }

    // ===============================
    // UPDATE HOUSE STATUS
    // ===============================
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<House> updateStatus(
            @PathVariable Long id,
            @RequestParam House.Status status) {

        return ResponseEntity.ok(
                houseService.updateStatus(id, status)
        );
    }
}