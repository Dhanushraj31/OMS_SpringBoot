package com.demo.order.serviceImpl;


import com.demo.order.dto.OrderResponse;
import com.demo.order.dto.ProductDTO;
import com.demo.order.feignclient.ProductClient;
import com.demo.order.feignclient.UserClient;
import com.demo.order.repository.OrderRepo;
import com.demo.order.service.OrderResponseService;
import com.demo.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderResponseServiceImpl implements OrderResponseService {

    private final ProductClient productClient;
    private final OrderRepo orderRepo;
    private final UserClient userClient;


    @Override
    public List<OrderResponse> orderInfo() {
        return orderRepo.findAll()
                .stream()
                .map(order -> new OrderResponse(
                        order,
                        userClient.getUserById(order.getUserId()),
                        productClient.getProductById(order.getProductId())
                ))
                .collect(Collectors.toList());
    }
}
