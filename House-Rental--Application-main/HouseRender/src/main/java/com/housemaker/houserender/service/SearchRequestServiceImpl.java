//package com.housemaker.houserender.service;
//
//import com.housemaker.houserender.model.House;
//import com.housemaker.houserender.model.SearchRequest;
//import com.housemaker.houserender.model.User;
//import com.housemaker.houserender.repository.HouseRepository;
//import com.housemaker.houserender.repository.SearchRequestRepository;
//import com.housemaker.houserender.repository.UserRepository;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//

//@Service
//public class SearchRequestServiceImpl implements SearchRequestService {
//
//    private final SearchRequestRepository requestRepository;
//    private final HouseRepository houseRepository;
//    private final UserRepository userRepository;
//
//    public SearchRequestServiceImpl(SearchRequestRepository requestRepository,
//                                    HouseRepository houseRepository,
//                                    UserRepository userRepository) {
//        this.requestRepository = requestRepository;
//        this.houseRepository = houseRepository;
//        this.userRepository = userRepository;
//    }
//
//    private User getCurrentUser() {
//        Authentication auth =
//                SecurityContextHolder.getContext().getAuthentication();
//
//        return userRepository.findByUsername(auth.getName())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
//    @Override
//    public SearchRequest createRequest(Long houseId) {
//
//        User seeker = getCurrentUser();
//
//        House house = houseRepository.findById(houseId)
//                .orElseThrow(() -> new RuntimeException("House not found"));
//
//        SearchRequest request = new SearchRequest();
//        request.setSeeker(seeker);
//        request.setHouse(house);
//        request.setStatus(SearchRequest.Status.PENDING);
//
//        return requestRepository.save(request);
//    }
//
//    @Override
//    public SearchRequest respondToRequest(Long requestId,
//                                          SearchRequest.Status status) {
//
//        User owner = getCurrentUser();
//
//        SearchRequest request = requestRepository.findById(requestId)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        if (!request.getHouse().getOwner()
//                .getId().equals(owner.getId())) {
//            throw new RuntimeException("Not authorized");
//        }
//
//        request.setStatus(status);
//
//        return requestRepository.save(request);
//    }
//
//    @Override
//    public List<SearchRequest> getMyRequests() {
//        return requestRepository.findBySeeker(getCurrentUser());
//    }
//
//    @Override
//    public List<SearchRequest> getRequestsForMyHouses() {
//        return requestRepository.findByHouseOwner(getCurrentUser());
//    }
//}

//package com.housemaker.houserender.service;
//
//import com.housemaker.houserender.model.House;
//import com.housemaker.houserender.model.SearchRequest;
//import com.housemaker.houserender.model.User;
//import com.housemaker.houserender.repository.HouseRepository;
//import com.housemaker.houserender.repository.SearchRequestRepository;
//import com.housemaker.houserender.repository.UserRepository;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class SearchRequestServiceImpl implements SearchRequestService {
//
//    private final SearchRequestRepository requestRepository;
//    private final HouseRepository houseRepository;
//    private final UserRepository userRepository;
//
//    public SearchRequestServiceImpl(SearchRequestRepository requestRepository,
//                                    HouseRepository houseRepository,
//                                    UserRepository userRepository) {
//        this.requestRepository = requestRepository;
//        this.houseRepository = houseRepository;
//        this.userRepository = userRepository;
//    }
//
//    private User getCurrentUser() {
//        Authentication auth =
//                SecurityContextHolder.getContext().getAuthentication();
//
//        return userRepository.findByUsername(auth.getName())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
//    @Override
//    public SearchRequest createRequest(Long houseId) {
//
//        User seeker = getCurrentUser();
//
//        House house = houseRepository.findById(houseId)
//                .orElseThrow(() -> new RuntimeException("House not found"));
//
//        if (house.getStatus() == House.Status.RENTED) {
//            throw new RuntimeException("House already rented");
//        }
//
//        boolean alreadyRequested =
//                requestRepository.existsBySeekerIdAndHouseId(
//                        seeker.getId(), houseId
//                );
//
//        if (alreadyRequested) {
//            throw new RuntimeException("You already requested this house");
//        }
//
//        SearchRequest request = new SearchRequest();
//        request.setSeeker(seeker);
//        request.setHouse(house);
//        request.setStatus(SearchRequest.Status.PENDING);
//
//        return requestRepository.save(request);
//    }
//
//    @Override
//    public SearchRequest respondToRequest(Long requestId,
//                                          SearchRequest.Status status) {
//
//        User owner = getCurrentUser();
//
//        SearchRequest request = requestRepository.findById(requestId)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        if (!request.getHouse().getOwner()
//                .getId().equals(owner.getId())) {
//            throw new RuntimeException("Not authorized");
//        }
//
//        House house = request.getHouse();
//
//        if (status == SearchRequest.Status.ACCEPTED) {
//
//            if (house.getStatus() == House.Status.RENTED) {
//                throw new RuntimeException("House already rented");
//            }
//
//            house.setStatus(House.Status.RENTED);
//            houseRepository.save(house);
//
//            // 🔥 Auto reject other pending requests
//            List<SearchRequest> pendingRequests =
//                    requestRepository.findByHouseIdAndStatus(
//                            house.getId(),
//                            SearchRequest.Status.PENDING
//                    );
//
//            for (SearchRequest r : pendingRequests) {
//                if (!r.getId().equals(request.getId())) {
//                    r.setStatus(SearchRequest.Status.REJECTED);
//                    requestRepository.save(r);
//                }
//            }
//        }
//
//        request.setStatus(status);
//
//        return requestRepository.save(request);
//    }
//
//    @Override
//    public List<SearchRequest> getMyRequests() {
//        return requestRepository.findBySeeker(getCurrentUser());
//    }
//
//    @Override
//    public List<SearchRequest> getRequestsForMyHouses() {
//        return requestRepository.findByHouseOwner(getCurrentUser());
//    }
//}

package com.housemaker.houserender.service;

import com.housemaker.houserender.dto.SearchRequestDTO;
import com.housemaker.houserender.model.House;
import com.housemaker.houserender.model.SearchRequest;
import com.housemaker.houserender.model.User;
import com.housemaker.houserender.repository.HouseRepository;
import com.housemaker.houserender.repository.SearchRequestRepository;
import com.housemaker.houserender.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchRequestServiceImpl implements SearchRequestService {

    private final SearchRequestRepository requestRepository;
    private final HouseRepository houseRepository;
    private final UserRepository userRepository;

    public SearchRequestServiceImpl(SearchRequestRepository requestRepository,
                                    HouseRepository houseRepository,
                                    UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.houseRepository = houseRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public SearchRequestDTO createRequest(Long houseId) {

        User seeker = getCurrentUser();

        House house = houseRepository.findById(houseId)
                .orElseThrow(() -> new RuntimeException("House not found"));

        if (house.getStatus() == House.Status.RENTED) {
            throw new RuntimeException("House already rented");
        }

        boolean alreadyRequested =
                requestRepository.existsBySeekerIdAndHouseId(
                        seeker.getId(), houseId
                );

        if (alreadyRequested) {
            throw new RuntimeException("You already requested this house");
        }

        SearchRequest request = new SearchRequest();
        request.setSeeker(seeker);
        request.setHouse(house);
        request.setStatus(SearchRequest.Status.PENDING);

        return new SearchRequestDTO(
                requestRepository.save(request)
        );
    }

    @Override
    public SearchRequestDTO respondToRequest(Long requestId,
                                             SearchRequest.Status status) {

        User owner = getCurrentUser();

        SearchRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getHouse().getOwner()
                .getId().equals(owner.getId())) {
            throw new RuntimeException("Not authorized");
        }

        House house = request.getHouse();

        if (status == SearchRequest.Status.ACCEPTED) {

            if (house.getStatus() == House.Status.RENTED) {
                throw new RuntimeException("House already rented");
            }

            house.setStatus(House.Status.RENTED);
            houseRepository.save(house);

            // Auto reject other pending requests
            List<SearchRequest> pendingRequests =
                    requestRepository.findByHouseIdAndStatus(
                            house.getId(),
                            SearchRequest.Status.PENDING
                    );

            for (SearchRequest r : pendingRequests) {
                if (!r.getId().equals(request.getId())) {
                    r.setStatus(SearchRequest.Status.REJECTED);
                    requestRepository.save(r);
                }
            }
        }

        request.setStatus(status);

        return new SearchRequestDTO(
                requestRepository.save(request)
        );
    }

    @Override
    public List<SearchRequestDTO> getMyRequests() {

        return requestRepository.findBySeeker(getCurrentUser())
                .stream()
                .map(SearchRequestDTO::new)
                .toList();
    }

    @Override
    public List<SearchRequestDTO> getRequestsForMyHouses() {

        return requestRepository.findByHouseOwner(getCurrentUser())
                .stream()
                .map(SearchRequestDTO::new)
                .toList();
    }
}