package com.demo.product.controller;

import com.demo.product.model.Product;
import com.demo.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/add/product")
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        Product prod = productService.addProduct(product);
        return ResponseEntity.status(201).body(prod);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Product>> getProduct(){
        List<Product> productList = productService.getProducts();
        return ResponseEntity.status(200).body(productList);
    }

    @GetMapping("/get/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id){
        Product product = productService.getProductById(id);
        return ResponseEntity.status(200).body(product);
    }

    @PutMapping("/update/product/{id}")
    public ResponseEntity<Product> updateProductById(@PathVariable String id, @RequestBody Product product){
        Product prod = productService.updateProd(id,product);
        return ResponseEntity.status(200).body(prod);
    }

    @DeleteMapping("/product/delete/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable String id){
        boolean del = productService.deleteProduct(id);
        if(del){
            return ResponseEntity.status(200).body("Product deleted with ID : " + id);
        }
        else{
            return ResponseEntity.status(500).body("Product Id " + id + " not found.");
        }
    }
}
