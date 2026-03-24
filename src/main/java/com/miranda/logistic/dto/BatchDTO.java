package com.miranda.logistic.dto;
import lombok.Data;
import java.time.LocalDate;


@Data
public class BatchDTO {
    private Long id;
    private int quantity;
    private int batchNumber;
    private LocalDate expiryDate;
    private Long productId;
    private String productName;
}
