package com.demo.product.serviceImpl;

import com.demo.product.model.Product;
import com.demo.product.repository.ProductRepo;
import com.demo.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final RabbitTemplate template;

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    @Override
    public Product addProduct(Product product) {
//        template.convertAndSend(exchangeName,routingKey,product);
        return productRepo.save(product);
    }

    @Override
    public Product getProductById(String prodId) {
        return productRepo.findById(prodId).orElse(null);
    }

    @Override
    public List<Product> getProducts() {
        template.convertAndSend(exchangeName,routingKey,productRepo.findAll());
        return productRepo.findAll();
    }

    @Override
    public Product updateProd(String prodId, Product product) {
        Product prod = productRepo.findById(prodId).orElse(null);
        if(prod != null){
            prod.setProductName(product.getProductName());
            prod.setProductCat(product.getProductCat());
            prod.setPrice(product.getPrice());
            prod.setRating(product.getRating());
            prod.setQuantity(product.getQuantity());
            return productRepo.save(prod);
        }
        return null;
    }

    @Override
    public boolean deleteProduct(String prodId) {
        if(productRepo.existsById(prodId)){
            productRepo.deleteById(prodId);
            return true;
        }
        return false;
    }
}
