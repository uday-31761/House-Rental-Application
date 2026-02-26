package com.housemaker.houserender.service;

import com.housemaker.houserender.dto.HouseResponseDTO;
import com.housemaker.houserender.dto.OwnerDetailsDTO;
import com.housemaker.houserender.model.House;
import com.housemaker.houserender.model.SearchRequest;
import com.housemaker.houserender.model.User;
import com.housemaker.houserender.repository.HouseRepository;
import com.housemaker.houserender.repository.SearchRequestRepository;
import com.housemaker.houserender.repository.UserRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HouseServiceImpl implements HouseService {

    private final HouseRepository houseRepository;
    private final CloudinaryService cloudinaryService;
    private final SearchRequestRepository searchRequestRepository;
    private final UserRepository userRepository;

    public HouseServiceImpl(HouseRepository houseRepository,
                            CloudinaryService cloudinaryService,
                            SearchRequestRepository searchRequestRepository,
                            UserRepository userRepository) {
        this.houseRepository = houseRepository;
        this.cloudinaryService = cloudinaryService;
        this.searchRequestRepository = searchRequestRepository;
        this.userRepository = userRepository;
    }

    // ===== HELPER METHOD =====
    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private HouseResponseDTO convertToDTO(House house) {

        User currentUser = getCurrentUser();
        boolean canViewVideo = false;

        // OWNER can always view
        if (currentUser.getRole() == User.Role.OWNER &&
                house.getOwner().getId().equals(currentUser.getId())) {
            canViewVideo = true;
        }

        // SEEKER can view only if ACCEPTED
        else if (currentUser.getRole() == User.Role.SEEKER) {
            canViewVideo = searchRequestRepository
                    .existsBySeekerAndHouseIdAndStatus(
                            currentUser,
                            house.getId(),
                            SearchRequest.Status.ACCEPTED
                    );
        }

        return new HouseResponseDTO(
                house.getId(),
                house.getTitle(),
                house.getAddress(),
                house.getDescription(),
                house.getPrice(),
                house.getCapacity(),
                house.getYearBuilt(),
                house.getLatitude(),
                house.getLongitude(),
                house.getStatus(),
                house.getVideoUrl(),
                house.getCreatedAt(),
                canViewVideo
        );
    }

    // ===== FIND ALL =====
    @Override
    public List<HouseResponseDTO> findAllHouses() {

        return houseRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ===== FIND BY OWNER =====
    @Override
    public List<HouseResponseDTO> findHousesByOwner(User owner) {

        return houseRepository.findByOwner(owner)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ===== SAVE HOUSE =====
    @Override
    public House saveHouse(House house,
                           MultipartFile videoFile) throws IOException {

        String videoUrl = cloudinaryService.uploadFile(videoFile);
        house.setVideoUrl(videoUrl);

        return houseRepository.save(house);
    }

    // ===== UPDATE STATUS =====
    @Override
    public House updateStatus(Long houseId,
                              House.Status status) {

        House house = houseRepository.findById(houseId)
                .orElseThrow(() -> new RuntimeException("House not found"));

        house.setStatus(status);

        return houseRepository.save(house);
    }

    // ===== OWNER DETAILS =====
    @Override
    public OwnerDetailsDTO getOwnerDetails(Long houseId) {

        User seeker = getCurrentUser();

        boolean allowed = searchRequestRepository
                .existsBySeekerAndHouseIdAndStatus(
                        seeker,
                        houseId,
                        SearchRequest.Status.ACCEPTED
                );

        if (!allowed) {
            throw new AccessDeniedException("Owner details not available");
        }

        House house = houseRepository.findById(houseId)
                .orElseThrow(() -> new RuntimeException("House not found"));

        User owner = house.getOwner();

        return new OwnerDetailsDTO(
                owner.getUsername(),
                owner.getEmail()
        );
    }

    // ===== FILTER =====
    @Override
    public List<HouseResponseDTO> filterHouses(double minPrice,
                                               double maxPrice,
                                               int capacity) {

        return houseRepository
                .findByPriceBetweenAndCapacityGreaterThanEqual(
                        minPrice,
                        maxPrice,
                        capacity
                )
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}