package com.inventoryrequest.service;

import com.inventoryrequest.dto.InventoryItemRequest;
import com.inventoryrequest.exception.BadRequestException;
import com.inventoryrequest.exception.ResourceNotFoundException;
import com.inventoryrequest.model.InventoryItem;
import com.inventoryrequest.repository.InventoryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryItemRepository inventoryRepository;

    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAllByOrderByNameAsc();
    }

    public InventoryItem getItemById(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found with ID: " + id));
    }

    @Transactional
    public InventoryItem createItem(InventoryItemRequest request) {
        if (inventoryRepository.existsByNameIgnoreCase(request.getName().trim())) {
            throw new BadRequestException("An inventory item with this name already exists");
        }

        InventoryItem item = InventoryItem.builder()
                .name(request.getName().trim())
                .category(request.getCategory().trim())
                .description(request.getDescription())
                .availableQuantity(request.getAvailableQuantity())
                .unit(request.getUnit().trim())
                .build();

        return inventoryRepository.save(item);
    }

    @Transactional
    public InventoryItem updateItem(Long id, InventoryItemRequest request) {
        InventoryItem existing = getItemById(id);

        existing.setName(request.getName().trim());
        existing.setCategory(request.getCategory().trim());
        existing.setDescription(request.getDescription());
        existing.setAvailableQuantity(request.getAvailableQuantity());
        existing.setUnit(request.getUnit().trim());

        return inventoryRepository.save(existing);
    }

    @Transactional
    public void deleteItem(Long id) {
        InventoryItem existing = getItemById(id);
        inventoryRepository.delete(existing);
    }
}
