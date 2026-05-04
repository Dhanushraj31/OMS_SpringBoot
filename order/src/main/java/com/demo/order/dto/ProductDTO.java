package com.demo.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    @Id
    private String productId;
    private String productName;
    private String productCat;
    private BigDecimal price;
    private BigDecimal quantity;
}
