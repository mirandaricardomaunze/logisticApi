package com.miranda.logistic.dto;
import com.miranda.logistic.entity.Product;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class TaxRateDTO {
    private Long id;
    private String  name;
    private String  description;
    private BigDecimal taxRate;
    private  Boolean active=true;
    private Product product;
}
