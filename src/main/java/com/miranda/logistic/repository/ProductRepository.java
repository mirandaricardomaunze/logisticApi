package com.miranda.logistic.repository;

import com.miranda.logistic.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByName(String name);
    boolean existsByBarcode(String barcode);
    boolean existsByReference(String reference);
    boolean existsById(Long id);

    boolean existsByNameAndIdNot(String name, Long id);
    boolean existsByBarcodeAndIdNot(String barcode, Long id);
    boolean existsByReferenceAndIdNot(String reference, Long id);

    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.batches")
    List<Product> findAllWithBatches();
}