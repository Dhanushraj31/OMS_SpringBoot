package com.demo.product.service;

import com.demo.product.model.Product;

import java.util.List;

public interface ProductService {

    public Product addProduct(Product product);
    public Product getProductById(String prodId);
    public List<Product> getProducts();
    public Product updateProd(String prodId, Product product);
    public boolean deleteProduct(String prodId);

}
