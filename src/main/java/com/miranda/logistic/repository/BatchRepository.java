package com.miranda.logistic.repository;

import com.miranda.logistic.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BatchRepository  extends JpaRepository<Batch,Long> {
   Boolean existsByBatchNumber(int batchNumber);
}
