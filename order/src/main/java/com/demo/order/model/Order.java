package com.demo.order.model;


import com.demo.order.enumurator.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "order")
public class Order {

    @Id
    private String orderId;
    private String userId;
    private String productId;
    private OrderStatus orderStatus;
    private BigDecimal quantity;
    private BigDecimal totalAmount;

}
