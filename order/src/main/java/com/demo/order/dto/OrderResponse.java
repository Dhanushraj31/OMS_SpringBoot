package com.demo.order.dto;


import com.demo.order.model.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

    private Order order;
    private UserDTO userDTO;
    private ProductDTO productDTO;

}

