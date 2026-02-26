package com.housemaker.houserender.repository;

import com.housemaker.houserender.model.House;
import com.housemaker.houserender.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HouseRepository
        extends JpaRepository<House, Long> {

    List<House> findByOwner(User owner);

    List<House> findByPriceBetweenAndCapacityGreaterThanEqual(
            double minPrice,
            double maxPrice,
            int capacity
    );
}
