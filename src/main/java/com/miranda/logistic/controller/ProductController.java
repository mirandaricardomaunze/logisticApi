package com.miranda.logistic.controller;

import com.miranda.logistic.dto.BatchDTO;
import com.miranda.logistic.dto.ProductDTO;
import com.miranda.logistic.entity.Product;
import com.miranda.logistic.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> findAll(){
        List<ProductDTO> products=productService.findAll();
        if (products.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(products);
    }


   @PostMapping
   public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO productDTO ){
        ProductDTO productCreated=productService.create(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productCreated);
   }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> upadte(@Valid @RequestBody ProductDTO productDTO,  @PathVariable Long id){
        ProductDTO productUpdated=productService.update(id,  productDTO);
        return ResponseEntity.ok(productUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductDTO>deleteById(@PathVariable Long id){
        productService.delete(id);
       return ResponseEntity.noContent().build();
    }

}