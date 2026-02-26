package com.housemaker.houserender.dto;

import com.housemaker.houserender.model.House;

import java.time.LocalDateTime;

public class HouseResponseDTO {

    private Long id;
    private String title;
    private String address;
    private String description;
    private double price;
    private int capacity;
    private int yearBuilt;
    private double latitude;
    private double longitude;
    private House.Status status;
    private String videoUrl;
    private LocalDateTime createdAt;

    private boolean canViewVideo;   // 🔥 IMPORTANT

    // ===== Constructor =====
    public HouseResponseDTO(Long id,
                            String title,
                            String address,
                            String description,
                            double price,
                            int capacity,
                            int yearBuilt,
                            double latitude,
                            double longitude,
                            House.Status status,
                            String videoUrl,
                            LocalDateTime createdAt,
                            boolean canViewVideo) {

        this.id = id;
        this.title = title;
        this.address = address;
        this.description = description;
        this.price = price;
        this.capacity = capacity;
        this.yearBuilt = yearBuilt;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.videoUrl = videoUrl;
        this.createdAt = createdAt;
        this.canViewVideo = canViewVideo;
    }

    // ===== Getters =====
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAddress() { return address; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getCapacity() { return capacity; }
    public int getYearBuilt() { return yearBuilt; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public House.Status getStatus() { return status; }
    public String getVideoUrl() { return videoUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isCanViewVideo() { return canViewVideo; }
}