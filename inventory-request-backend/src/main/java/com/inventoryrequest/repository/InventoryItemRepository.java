package com.inventoryrequest.repository;

import com.inventoryrequest.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    boolean existsByNameIgnoreCase(String name);
    List<InventoryItem> findAllByOrderByNameAsc();
}
