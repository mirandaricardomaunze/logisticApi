package com.miranda.logistic.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductDTO {
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;
    private String description;
    @NotBlank(message = "Barcode is required")
    private String barcode;
    @NotBlank(message = "Reference is required")
    private String reference;
    @NotBlank(message = "SKU is required")
    private String sku;
    @NotNull(message = "Purchase price is required")
    @DecimalMin( value = "0.0", inclusive = false)
    private BigDecimal purchasePrice;
    @NotNull(message = "Sale price is required")
    @DecimalMin( value = "0.0", inclusive = false)
    private BigDecimal salePrice;
    private Boolean active;
    private Long taxRateId;
    private List<BatchDTO> batches;
}
