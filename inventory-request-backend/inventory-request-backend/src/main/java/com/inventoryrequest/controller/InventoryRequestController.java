package com.inventoryrequest.controller;

import com.inventoryrequest.dto.ReviewRequest;
import com.inventoryrequest.dto.StockRequestDto;
import com.inventoryrequest.model.StockRequest;
import com.inventoryrequest.service.InventoryRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class InventoryRequestController {

    private final InventoryRequestService requestService;

    @PostMapping
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<StockRequest> submitRequest(
            @Valid @RequestBody StockRequestDto dto,
            Authentication authentication) {
        StockRequest created = requestService.createRequest(dto, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<List<StockRequest>> getMyRequests(Authentication authentication) {
        return ResponseEntity.ok(requestService.getMyRequests(authentication.getName()));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<StockRequest>> getAllRequests() {
        return ResponseEntity.ok(requestService.getAllRequests());
    }

    @PatchMapping("/{id}/review")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<StockRequest> reviewRequest(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequest reviewRequest,
            Authentication authentication) {
        return ResponseEntity.ok(requestService.reviewRequest(id, reviewRequest, authentication.getName()));
    }
}
