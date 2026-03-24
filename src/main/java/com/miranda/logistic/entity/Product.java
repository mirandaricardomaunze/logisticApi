package com.miranda.logistic.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;


@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {
    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
    @Column(nullable = false, unique = true)
   private String name;
   private String description;
   @Column(nullable = false, unique = true)
   private String barcode;
   @Column(nullable = false, unique = true)
   private String reference;
   private String sku;
   private BigDecimal price;
   @Column(nullable = false)
   private BigDecimal purchasePrice;
   @Column(nullable = false)
   private BigDecimal salePrice;
   private  Boolean active=true;

   // One product → many batches
   @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
   private List<Batch> batches;

   // Many products → one tax rate
   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "tax_rate_id")
   private TaxRate taxRate;
   private  int setTaxRateId;
}
