package com.inventoryrequest.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class InventoryItemRequest {
    @NotBlank(message = "Item name is required")
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    private String description;

    @NotNull(message = "Available quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer availableQuantity;

    @NotBlank(message = "Unit is required (e.g., pieces, boxes)")
    private String unit;
}
