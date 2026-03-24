package com.miranda.logistic.controller;

import com.miranda.logistic.dto.BatchDTO;
import com.miranda.logistic.service.BatchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/batches")
public class BatchController {
    private final BatchService batchService;


  @GetMapping
   public  ResponseEntity<List<BatchDTO>> findAll(){
      List<BatchDTO> product=batchService.findAll();
      return ResponseEntity.ok(product);
  }


  @PostMapping
    public ResponseEntity<BatchDTO> create(@Valid @RequestBody BatchDTO batchDTO){
      batchService.create(batchDTO);
      return ResponseEntity.status(HttpStatus.CREATED).body(batchDTO);
}

@PutMapping("/{id}")
    public ResponseEntity<BatchDTO> update(@Valid @RequestBody BatchDTO batchDTO, @PathVariable Long id){
      BatchDTO batchUpdate=batchService.update(id,batchDTO);
      return ResponseEntity.ok(batchUpdate);
}

@DeleteMapping("/{id}")
    public ResponseEntity<BatchDTO> delete(@PathVariable Long id){
      batchService.delete(id);
      return ResponseEntity.noContent().build();
}
}
