package com.demo.order.controller;

import com.demo.order.dto.OrderResponse;
import com.demo.order.service.OrderResponseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderResponseController {

    private final OrderResponseService orderResponseService;

    @GetMapping("/get/order-details")
    public ResponseEntity<List<OrderResponse>> orderInfo(){
        List<OrderResponse> orderResponse = orderResponseService.orderInfo();
        return ResponseEntity.status(200).body(orderResponse);
    }
}
