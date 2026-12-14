package com.inventoryrequest.repository;

import com.inventoryrequest.model.StockRequest;
import com.inventoryrequest.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StockRequestRepository extends JpaRepository<StockRequest, Long> {
    List<StockRequest> findByRequestedByOrderByCreatedAtDesc(User user);
    List<StockRequest> findAllByOrderByCreatedAtDesc();
}
