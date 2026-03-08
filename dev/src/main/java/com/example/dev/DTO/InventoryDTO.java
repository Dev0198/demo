package com.example.dev.DTO;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Date;

@Data
public class InventoryDTO {
    @NotBlank(message = "Product name is required")
    private String productName;

    @NotBlank(message = "Product code is required")
    private String productCode;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    private Double price;

    @NotBlank(message = "Warehouse location is required")
    private String warehouseLocation;

    @NotNull(message = "Creation date is required")
    private Date creationDate;

    @NotNull(message = "Expiration date is required")
    private Date expirationDate;
}
