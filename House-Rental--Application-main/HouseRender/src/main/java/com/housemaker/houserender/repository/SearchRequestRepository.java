//package com.housemaker.houserender.repository;
//
//import com.housemaker.houserender.model.SearchRequest;
//import com.housemaker.houserender.model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//
//public interface SearchRequestRepository
//        extends JpaRepository<SearchRequest, Long> {
//
//    boolean existsBySeekerAndHouseIdAndStatus(
//            User seeker,
//            Long houseId,
//            SearchRequest.Status status
//    );
//
//    List<SearchRequest> findBySeeker(User seeker);
//
//    List<SearchRequest> findByHouseOwner(User owner);
//    
//    List<SearchRequest> findByHouseOwnerId(Long ownerId);
//    
//    boolean existsBySeekerIdAndHouseId(Long seekerId, Long houseId);
//    
//    List<SearchRequest> findBySeekerId(Long seekerId);
//}


package com.housemaker.houserender.repository;

import com.housemaker.houserender.model.SearchRequest;
import com.housemaker.houserender.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SearchRequestRepository extends JpaRepository<SearchRequest, Long> 
{
	
	boolean existsBySeekerAndHouseIdAndStatus(User seeker, Long houseId, SearchRequest.Status status);

    // Prevent duplicate request
    boolean existsBySeekerIdAndHouseId(Long seekerId, Long houseId);

    // Seeker views own requests
    List<SearchRequest> findBySeeker(User seeker);

    // Owner views requests for their houses
    List<SearchRequest> findByHouseOwner(User owner);

    // Used for auto-reject logic
    List<SearchRequest> findByHouseIdAndStatus(
            Long houseId,
            SearchRequest.Status status
    );
}