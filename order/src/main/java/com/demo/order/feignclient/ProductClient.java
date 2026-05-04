package com.demo.order.feignclient;

import com.demo.order.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service",url = "${product.service.url}")
public interface ProductClient {

    @GetMapping("/api/get/product/{id}")
    public ProductDTO getProductById(@PathVariable String id);
}
