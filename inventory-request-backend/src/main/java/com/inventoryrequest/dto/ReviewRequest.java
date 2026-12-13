package com.inventoryrequest.dto;

import com.inventoryrequest.enums.RequestStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewRequest {
    @NotNull(message = "Status is required (APPROVED or REJECTED)")
    private RequestStatus status;

    private String adminRemarks;
}
