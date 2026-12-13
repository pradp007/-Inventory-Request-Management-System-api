package com.inventoryrequest.service;

import com.inventoryrequest.dto.ReviewRequest;
import com.inventoryrequest.dto.StockRequestDto;
import com.inventoryrequest.enums.RequestStatus;
import com.inventoryrequest.exception.BadRequestException;
import com.inventoryrequest.exception.ResourceNotFoundException;
import com.inventoryrequest.model.InventoryItem;
import com.inventoryrequest.model.StockRequest;
import com.inventoryrequest.model.User;
import com.inventoryrequest.repository.InventoryItemRepository;
import com.inventoryrequest.repository.StockRequestRepository;
import com.inventoryrequest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryRequestService {

    private final StockRequestRepository requestRepository;
    private final InventoryItemRepository inventoryRepository;
    private final UserRepository userRepository;

    @Transactional
    public StockRequest createRequest(StockRequestDto dto, String staffEmail) {
        User staff = userRepository.findByEmail(staffEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));

        InventoryItem item = inventoryRepository.findById(dto.getItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found with ID: " + dto.getItemId()));

        if (dto.getRequestedQuantity() > item.getAvailableQuantity()) {
            throw new BadRequestException(
                    String.format("Requested quantity (%d) exceeds available stock (%d %s) for '%s'",
                            dto.getRequestedQuantity(), item.getAvailableQuantity(), item.getUnit(), item.getName())
            );
        }

        StockRequest stockRequest = StockRequest.builder()
                .item(item)
                .requestedBy(staff)
                .requestedQuantity(dto.getRequestedQuantity())
                .purpose(dto.getPurpose().trim())
                .status(RequestStatus.PENDING)
                .build();

        return requestRepository.save(stockRequest);
    }

    public List<StockRequest> getMyRequests(String staffEmail) {
        User staff = userRepository.findByEmail(staffEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
        return requestRepository.findByRequestedByOrderByCreatedAtDesc(staff);
    }

    public List<StockRequest> getAllRequests() {
        return requestRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public StockRequest reviewRequest(Long requestId, ReviewRequest reviewDto, String adminEmail) {
        if (reviewDto.getStatus() == RequestStatus.PENDING) {
            throw new BadRequestException("Review decision must be either APPROVED or REJECTED");
        }

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Admin user not found"));

        StockRequest stockRequest = requestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory request not found with ID: " + requestId));

        if (stockRequest.getStatus() != RequestStatus.PENDING) {
            throw new BadRequestException("This request has already been " + stockRequest.getStatus());
        }

        if (reviewDto.getStatus() == RequestStatus.APPROVED) {
            InventoryItem item = stockRequest.getItem();

            if (stockRequest.getRequestedQuantity() > item.getAvailableQuantity()) {
                throw new BadRequestException(
                        String.format("Cannot approve: requested quantity (%d) exceeds current available stock (%d)",
                                stockRequest.getRequestedQuantity(), item.getAvailableQuantity())
                );
            }

            item.setAvailableQuantity(item.getAvailableQuantity() - stockRequest.getRequestedQuantity());
            inventoryRepository.save(item);
        }

        stockRequest.setStatus(reviewDto.getStatus());
        stockRequest.setAdminRemarks(reviewDto.getAdminRemarks());
        stockRequest.setReviewedBy(admin);
        stockRequest.setReviewedAt(LocalDateTime.now());

        return requestRepository.save(stockRequest);
    }
}
