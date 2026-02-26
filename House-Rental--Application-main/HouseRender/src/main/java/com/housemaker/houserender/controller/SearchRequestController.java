////package com.housemaker.houserender.controller;
////
////import com.housemaker.houserender.model.SearchRequest;
////import com.housemaker.houserender.service.SearchRequestService;
////import org.springframework.http.ResponseEntity;
////import org.springframework.security.access.prepost.PreAuthorize;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/requests")
////@CrossOrigin(origins = "*")
////public class SearchRequestController {
////
////    private final SearchRequestService requestService;
////
////    public SearchRequestController(SearchRequestService requestService) {
////        this.requestService = requestService;
////    }
////
////    // Seeker sends request
////    @PostMapping("/{houseId}")
////    @PreAuthorize("hasRole('SEEKER')")
////    public ResponseEntity<SearchRequest> createRequest(@PathVariable Long houseId) {
////        return ResponseEntity.ok(requestService.createRequest(houseId));
////    }
////
////    // Owner responds
////    @PostMapping("/{requestId}/respond")
////    @PreAuthorize("hasRole('OWNER')")
////    public ResponseEntity<SearchRequest> respond(
////            @PathVariable Long requestId,
////            @RequestParam SearchRequest.Status status) {
////
////        return ResponseEntity.ok(requestService.respondToRequest(requestId, status));
////    }
////
////    // Seeker views own requests
////    @GetMapping("/my")
////    @PreAuthorize("hasRole('SEEKER')")
////    public ResponseEntity<List<SearchRequest>> myRequests() {
////        return ResponseEntity.ok(requestService.getMyRequests());
////    }
////
////    // Owner views requests for their houses
////    @GetMapping("/owner")
////    @PreAuthorize("hasRole('OWNER')")
////    public ResponseEntity<List<SearchRequest>> ownerRequests() {
////        return ResponseEntity.ok(requestService.getRequestsForMyHouses());
////    }
////}
//
//package com.housemaker.houserender.controller;
//
//import com.housemaker.houserender.model.House;
//import com.housemaker.houserender.model.SearchRequest;
//import com.housemaker.houserender.model.User;
//import com.housemaker.houserender.repository.HouseRepository;
//import com.housemaker.houserender.repository.SearchRequestRepository;
//import com.housemaker.houserender.repository.UserRepository;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/search-requests")
//@CrossOrigin("*")
//public class SearchRequestController {
//
//    private final SearchRequestRepository searchRequestRepository;
//    private final HouseRepository houseRepository;
//    private final UserRepository userRepository;
//
//    public SearchRequestController(SearchRequestRepository searchRequestRepository,
//                                   HouseRepository houseRepository,
//                                   UserRepository userRepository) {
//        this.searchRequestRepository = searchRequestRepository;
//        this.houseRepository = houseRepository;
//        this.userRepository = userRepository;
//    }
//
////    // SEEKER → Send Request
////    @PostMapping("/{houseId}")
////    @PreAuthorize("hasRole('SEEKER')")
////    public ResponseEntity<SearchRequest> createRequest(@PathVariable Long houseId) {
////
////        String username = SecurityContextHolder.getContext().getAuthentication().getName();
////
////        User seeker = userRepository.findByUsername(username)
////                .orElseThrow(() -> new RuntimeException("Seeker not found"));
////
////        House house = houseRepository.findById(houseId)
////                .orElseThrow(() -> new RuntimeException("House not found"));
////
////        if (house.getStatus() == House.Status.RENTED) {
////            throw new RuntimeException("House already rented");
////        }
////
////        SearchRequest request = new SearchRequest();
////        request.setSeeker(seeker);
////        request.setHouse(house);
////
////        return ResponseEntity.ok(searchRequestRepository.save(request));
////    }
//    
//    @PostMapping("/{houseId}")
//    @PreAuthorize("hasRole('SEEKER')")
//    public ResponseEntity<SearchRequest> createRequest(@PathVariable Long houseId) {
//
//        String username = SecurityContextHolder.getContext().getAuthentication().getName();
//
//        User seeker = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        House house = houseRepository.findById(houseId)
//                .orElseThrow(() -> new RuntimeException("House not found"));
//
//        if (house.getStatus() == House.Status.RENTED) {
//            throw new RuntimeException("House already rented");
//        }
//
//        // 🔥 NEW CHECK — Prevent duplicate request
//        boolean alreadyRequested =
//                searchRequestRepository.existsBySeekerIdAndHouseId(seeker.getId(), houseId);
//
//        if (alreadyRequested) {
//            throw new RuntimeException("You already requested this house");
//        }
//
//        SearchRequest request = new SearchRequest();
//        request.setSeeker(seeker);
//        request.setHouse(house);
//
//        return ResponseEntity.ok(searchRequestRepository.save(request));
//    }
//
////    // OWNER → View Requests For Their Houses
////    @GetMapping
////    @PreAuthorize("hasRole('OWNER')")
////    public ResponseEntity<List<SearchRequest>> getAllRequests() {
////        return ResponseEntity.ok(searchRequestRepository.findAll());
////    }
//    
//    @GetMapping
//    @PreAuthorize("hasRole('OWNER')")
//    public ResponseEntity<List<SearchRequest>> getOwnerRequests() {
//
//        String username = SecurityContextHolder.getContext().getAuthentication().getName();
//
//        User owner = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<SearchRequest> requests =
//                searchRequestRepository.findByHouseOwnerId(owner.getId());
//
//        return ResponseEntity.ok(requests);
//    }
//
//    // OWNER → Accept / Reject
//    @PatchMapping("/{id}/status")
//    @PreAuthorize("hasRole('OWNER')")
//    public ResponseEntity<SearchRequest> updateStatus(
//            @PathVariable Long id,
//            @RequestParam SearchRequest.Status status) {
//
//        SearchRequest request = searchRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        request.setStatus(status);
//
//        // If accepted → mark house as rented
//        if (status == SearchRequest.Status.ACCEPTED) {
//            House house = request.getHouse();
//            house.setStatus(House.Status.RENTED);
//            houseRepository.save(house);
//        }
//
//        return ResponseEntity.ok(searchRequestRepository.save(request));
//    }
//    
// // SEEKER → View My Requests
//    @GetMapping("/my")
//    @PreAuthorize("hasRole('SEEKER')")
//    public ResponseEntity<List<SearchRequest>> getMyRequests() {
//
//        String username = SecurityContextHolder.getContext().getAuthentication().getName();
//
//        User seeker = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<SearchRequest> myRequests =
//                searchRequestRepository.findBySeekerId(seeker.getId());
//
//        return ResponseEntity.ok(myRequests);
//    }
//    
// // SEEKER → Cancel Request
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('SEEKER')")
//    public ResponseEntity<String> cancelRequest(@PathVariable Long id) {
//
//        String username = SecurityContextHolder.getContext().getAuthentication().getName();
//
//        User seeker = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        SearchRequest request = searchRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        // 🔥 Security Check
//        if (!request.getSeeker().getId().equals(seeker.getId())) {
//            throw new RuntimeException("You can only cancel your own requests");
//        }
//
//        if (request.getStatus() != SearchRequest.Status.PENDING) {
//            throw new RuntimeException("Only pending requests can be cancelled");
//        }
//
//        searchRequestRepository.delete(request);
//
//        return ResponseEntity.ok("Request cancelled successfully");
//    }
//}


//package com.housemaker.houserender.controller;
//
//import com.housemaker.houserender.model.SearchRequest;
//import com.housemaker.houserender.service.SearchRequestService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/search-requests")
//@CrossOrigin("*")
//public class SearchRequestController {
//
//    private final SearchRequestService searchRequestService;
//
//    public SearchRequestController(SearchRequestService searchRequestService) {
//        this.searchRequestService = searchRequestService;
//    }
//
//    // SEEKER → Send Request
//    @PostMapping("/{houseId}")
//    @PreAuthorize("hasRole('SEEKER')")
//    public ResponseEntity<SearchRequest> createRequest(
//            @PathVariable Long houseId) {
//
//        return ResponseEntity.ok(
//                searchRequestService.createRequest(houseId)
//        );
//    }
//
//    // OWNER → View Requests For Their Houses
//    @GetMapping("/owner")
//    @PreAuthorize("hasRole('OWNER')")
//    public ResponseEntity<List<SearchRequest>> getOwnerRequests() {
//
//        return ResponseEntity.ok(
//                searchRequestService.getRequestsForMyHouses()
//        );
//    }
//
//    // OWNER → Accept / Reject
//    @PatchMapping("/{requestId}/status")
//    @PreAuthorize("hasRole('OWNER')")
//    public ResponseEntity<SearchRequest> respond(
//            @PathVariable Long requestId,
//            @RequestParam SearchRequest.Status status) {
//
//        return ResponseEntity.ok(
//                searchRequestService.respondToRequest(requestId, status)
//        );
//    }
//
//    // SEEKER → View My Requests
//    @GetMapping("/my")
//    @PreAuthorize("hasRole('SEEKER')")
//    public ResponseEntity<List<SearchRequest>> getMyRequests() {
//
//        return ResponseEntity.ok(
//                searchRequestService.getMyRequests()
//        );
//    }
//}


package com.housemaker.houserender.controller;

import com.housemaker.houserender.dto.SearchRequestDTO;
import com.housemaker.houserender.model.SearchRequest;
import com.housemaker.houserender.service.SearchRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search-requests")
@CrossOrigin("*")
public class SearchRequestController {

    private final SearchRequestService searchRequestService;

    public SearchRequestController(SearchRequestService searchRequestService) {
        this.searchRequestService = searchRequestService;
    }

    // SEEKER → Send Request
    @PostMapping("/{houseId}")
    @PreAuthorize("hasRole('SEEKER')")
    public ResponseEntity<SearchRequestDTO> createRequest(
            @PathVariable Long houseId) {

        return ResponseEntity.ok(
                searchRequestService.createRequest(houseId)
        );
    }

    // OWNER → View Requests For Their Houses
    @GetMapping("/owner")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<List<SearchRequestDTO>> getOwnerRequests() {

        return ResponseEntity.ok(
                searchRequestService.getRequestsForMyHouses()
        );
    }

    // OWNER → Accept / Reject
    @PatchMapping("/{requestId}/status")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<SearchRequestDTO> respond(
            @PathVariable Long requestId,
            @RequestParam SearchRequest.Status status) {

        return ResponseEntity.ok(
                searchRequestService.respondToRequest(requestId, status)
        );
    }

    // SEEKER → View My Requests
    @GetMapping("/my")
    @PreAuthorize("hasRole('SEEKER')")
    public ResponseEntity<List<SearchRequestDTO>> getMyRequests() {

        return ResponseEntity.ok(
                searchRequestService.getMyRequests()
        );
    }
}