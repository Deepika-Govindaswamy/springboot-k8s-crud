package com.kubernetes.springboot.database_demo.service;

import com.kubernetes.springboot.database_demo.entity.ProductEntity;
import com.kubernetes.springboot.database_demo.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public ResponseEntity<ProductEntity> saveProduct(ProductEntity productEntity) {
        return new ResponseEntity(productRepository.save(productEntity), HttpStatus.CREATED);
    }

    public ResponseEntity<ProductEntity> getAllProductDetails () {
        return new ResponseEntity (productRepository.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<ProductEntity> getProductDetailsOnId (Long id){
        return new ResponseEntity (productRepository.findById(id), HttpStatus.OK);
    }

}
