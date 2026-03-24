package com.miranda.logistic.service;

import com.miranda.logistic.dto.ProductDTO;
import com.miranda.logistic.entity.Batch;
import com.miranda.logistic.entity.Product;
import com.miranda.logistic.mapper.BatchMapper;
import com.miranda.logistic.mapper.ProductMapper;
import com.miranda.logistic.repository.ProductRepository;
import com.miranda.logistic.repository.TaxRateRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final TaxRateRepository taxRateRepository;
    private final ProductMapper productMapper;
    private final BatchMapper batchMapper;

    @Transactional()
    public List<ProductDTO> findAll(){
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }

    public ProductDTO findById (Long id){
        Product product =productRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Product not found "+id));
        return productMapper.toDTO(product);
    }

    @Transactional
    public ProductDTO create(ProductDTO productDTO) {
        // Check unique constraints
        if (productRepository.existsByBarcode(productDTO.getBarcode())) {
            throw new IllegalArgumentException("Product already exists with barcode " + productDTO.getBarcode());
        }
        if (productRepository.existsByName(productDTO.getName())) {
            throw new IllegalArgumentException("Product already exists with name " + productDTO.getName());
        }
        if (productRepository.existsByReference(productDTO.getReference())) {
            throw new IllegalArgumentException("Product already exists with reference " + productDTO.getReference());
        }

        Product product = productMapper.toEntity(productDTO);

        // Set taxRate if provided
        if (productDTO.getTaxRateId() != null) {
            taxRateRepository.findById(productDTO.getTaxRateId())
                    .ifPresent(product::setTaxRate);
        }

        // Set product reference in batches
        if (productDTO.getBatches() != null) {
            List<Batch> batches = productDTO.getBatches().stream()
                    .map(batch -> {
                        Batch b = batchMapper.toEntity(batch);
                        b.setProduct(product);
                        return b;
                    }).toList();
            product.setBatches(batches);
        }

        Product savedProduct = productRepository.save(product);
        return productMapper.toDTO(savedProduct);
    }
    //Update product by id
    public ProductDTO update(Long id, ProductDTO productDTO) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found " + id));

        // Check if product exists
        if (productRepository.existsByBarcode(productDTO.getBarcode()) &&
                !existingProduct.getBarcode().equals(productDTO.getBarcode())) {
            throw new IllegalArgumentException("Another product already has this barcode");
        }

        // Update
        existingProduct.setName(productDTO.getName());
        existingProduct.setDescription(productDTO.getDescription());
        existingProduct.setBarcode(productDTO.getBarcode());
        existingProduct.setReference(productDTO.getReference());
        existingProduct.setSku(productDTO.getSku());
        existingProduct.setPurchasePrice(productDTO.getPurchasePrice());
        existingProduct.setSalePrice(productDTO.getSalePrice());
        existingProduct.setActive(productDTO.getActive());

        // Update TaxRate
        if (productDTO.getTaxRateId() != null) {
            existingProduct.setTaxRate(
                    taxRateRepository.findById(productDTO.getTaxRateId()).orElse(null)
            );
        }

        // Update batches
        existingProduct.setBatches(
                productDTO.getBatches() != null
                        ? productDTO.getBatches().stream()
                        .map(batchMapper::toEntity)
                        .toList()
                        : null
        );

        // Persist on database
        Product updatedProduct = productRepository.save(existingProduct);

        return productMapper.toDTO(updatedProduct);
    }


    public void delete(Long id){
        productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found " + id));
        productRepository.deleteById(id);
    }

}