package com.miranda.logistic.service;
import com.miranda.logistic.dto.BatchDTO;
import com.miranda.logistic.entity.Batch;
import com.miranda.logistic.mapper.BatchMapper;
import com.miranda.logistic.repository.BatchRepository;
import com.miranda.logistic.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BatchService {
    private final BatchRepository batchRepository;
    private final BatchMapper batchMapper;
    private final ProductRepository productRepository;

    public List<BatchDTO>  findAll(){
      return   batchRepository.findAll()
                 .stream()
                 .map(batchMapper::toDTO)
                 .toList();
    }

    public BatchDTO create(BatchDTO batchDTO){
        if (batchRepository.existsByBatchNumber(batchDTO.getBatchNumber())){
            throw new IllegalArgumentException("Batch number already exists!");
        }
        Batch batch = batchMapper.toEntity(batchDTO);
        return batchMapper.toDTO(batchRepository.save(batch));
    }

    public BatchDTO update(Long id, BatchDTO batchDTO) {
        //find batch existing
        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Batch with id " + id + " not found"));

        //update batch with DTO
        batchMapper.updateEntityFromDTO(batchDTO, batch);

        //  if necessary update product
        if (batchDTO.getProductId() != null) {
            batch.setProduct(productRepository.findById(batchDTO.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found")));
        }

        // Persist on database
        Batch updated = batchRepository.save(batch);

        // 5. Return DTO
        return batchMapper.toDTO(updated);
    }


    public void delete(Long id){
       Batch batch = batchRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Batch not found! "));
       batchRepository.delete(batch);
    }
}
