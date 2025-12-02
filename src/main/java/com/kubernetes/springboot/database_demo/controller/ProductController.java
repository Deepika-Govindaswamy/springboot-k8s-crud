package com.kubernetes.springboot.database_demo.controller;

import com.kubernetes.springboot.database_demo.entity.ProductEntity;
import com.kubernetes.springboot.database_demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    /**
     * Returns all products from the database
     * @return Response entity of type Product Entity
     */
    @GetMapping ("/get-all")
    public ResponseEntity<ProductEntity> getAll () {
        return  productService.getAllProductDetails();
    }


    /**
     * Returns the details of the products from the database based on ID
     * @return Response entity of type Product Entity that is returned based on ID
     */
    @GetMapping ("/get/{id}")
    public ResponseEntity<ProductEntity> getById (@PathVariable Long id){
        return productService.getProductDetailsOnId(id);
    }


    /**
     * Saves new product details into the database
     * @return Response entity of type Product Entity that is saved in the database
     */
    @PostMapping ("add-product")
    public ResponseEntity<ProductEntity> addProduct (@RequestBody ProductEntity productEntity) {
        return productService.saveProduct(productEntity);
    }
}
