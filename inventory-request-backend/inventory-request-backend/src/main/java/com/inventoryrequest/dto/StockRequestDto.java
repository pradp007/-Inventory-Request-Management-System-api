package com.inventoryrequest.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StockRequestDto {
    @NotNull(message = "Inventory item ID is required")
    private Long itemId;

    @NotNull(message = "Requested quantity is required")
    @Min(value = 1, message = "Requested quantity must be at least 1")
    private Integer requestedQuantity;

    @NotBlank(message = "Purpose is required")
    private String purpose;
}
