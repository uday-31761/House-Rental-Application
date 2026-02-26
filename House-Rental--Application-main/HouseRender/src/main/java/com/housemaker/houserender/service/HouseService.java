package com.housemaker.houserender.service;

import com.housemaker.houserender.dto.HouseResponseDTO;
import com.housemaker.houserender.dto.OwnerDetailsDTO;
import com.housemaker.houserender.model.House;
import com.housemaker.houserender.model.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface HouseService {

    List<HouseResponseDTO> findAllHouses();

    List<HouseResponseDTO> findHousesByOwner(User owner);

    House saveHouse(House house, MultipartFile videoFile) throws IOException;

    House updateStatus(Long houseId, House.Status status);

    OwnerDetailsDTO getOwnerDetails(Long houseId);

    List<HouseResponseDTO> filterHouses(double minPrice,
                                        double maxPrice,
                                        int capacity);
}