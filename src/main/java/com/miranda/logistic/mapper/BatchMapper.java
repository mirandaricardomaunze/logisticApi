package com.miranda.logistic.mapper;

import com.miranda.logistic.dto.BatchDTO;
import com.miranda.logistic.entity.Batch;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface BatchMapper {
    // Entity → DTO
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    BatchDTO toDTO(Batch batch);

    // DTO → Entity (create)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    Batch toEntity(BatchDTO batchDTO);

    // DTO → Entity ( update of object existing)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(BatchDTO batchDTO, @MappingTarget Batch batch);
}
