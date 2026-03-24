package com.miranda.logistic.mapper;
import com.miranda.logistic.dto.ProductDTO;
import com.miranda.logistic.entity.Product;
import org.mapstruct.*;



@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toDTO(Product product);
    Product toEntity(ProductDTO dto);
}