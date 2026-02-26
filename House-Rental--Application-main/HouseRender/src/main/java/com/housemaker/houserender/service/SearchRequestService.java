//package com.housemaker.houserender.service;
//
//import com.housemaker.houserender.model.SearchRequest;
//
//import java.util.List;
//
//public interface SearchRequestService {
//
//    SearchRequest createRequest(Long houseId);
//
//    SearchRequest respondToRequest(Long requestId, SearchRequest.Status status);
//
//    List<SearchRequest> getMyRequests();
//
//    List<SearchRequest> getRequestsForMyHouses();
//}


package com.housemaker.houserender.service;

import com.housemaker.houserender.model.SearchRequest;
import com.housemaker.houserender.dto.SearchRequestDTO;

import java.util.List;

public interface SearchRequestService {

//    SearchRequest createRequest(Long houseId);
//
//    SearchRequest respondToRequest(Long requestId,
//                                   SearchRequest.Status status);
//
//    List<SearchRequest> getMyRequests();
//
//    List<SearchRequest> getRequestsForMyHouses();
	
	

	SearchRequestDTO createRequest(Long houseId);

	SearchRequestDTO respondToRequest(Long requestId, SearchRequest.Status status);

	List<SearchRequestDTO> getMyRequests();

	List<SearchRequestDTO> getRequestsForMyHouses();
}