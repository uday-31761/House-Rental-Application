package com.housemaker.houserender.dto;

import com.housemaker.houserender.model.SearchRequest;

public class SearchRequestDTO {

    private Long id;
    private String houseTitle;
    private String seekerUsername;
    private String status;

    public SearchRequestDTO(SearchRequest request) {
        this.id = request.getId();
        this.houseTitle = request.getHouse().getTitle();
        this.seekerUsername = request.getSeeker().getUsername();
        this.status = request.getStatus().name();
    }

    public Long getId() { return id; }
    public String getHouseTitle() { return houseTitle; }
    public String getSeekerUsername() { return seekerUsername; }
    public String getStatus() { return status; }
}