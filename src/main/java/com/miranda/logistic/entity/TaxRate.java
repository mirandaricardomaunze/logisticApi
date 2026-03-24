package com.miranda.logistic.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "tax_rates")
@AllArgsConstructor
@NoArgsConstructor
public class TaxRate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false,unique = true)
    private String  name;
    private String  description;
    @Column(nullable = false)
    private BigDecimal taxRate;
    private  Boolean active=true;

    // One tax rate → many products
    @OneToMany(mappedBy = "taxRate", fetch = FetchType.LAZY)
    private List<Product> products;
}
