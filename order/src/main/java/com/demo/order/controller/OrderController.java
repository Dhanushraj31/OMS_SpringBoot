package com.demo.order.controller;


import com.demo.order.model.Order;
import com.demo.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place/order")
    public ResponseEntity<Order> placeOrder(@RequestBody Order order){
        Order ord = orderService.placeOrder(order);
        return ResponseEntity.status(201).body(ord);
    }

    @GetMapping("/get/orders")
    public ResponseEntity<List<Order>> getAllOrders(){
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.status(200).body(orders);
    }

    @GetMapping("/get/order/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable String orderId){
        Order order = orderService.getOrderById(orderId);
        return ResponseEntity.status(200).body(order);
    }

    @PutMapping("/update/order/{orderId}")
    public ResponseEntity<Order> updateOrderById(@PathVariable String orderId, @RequestBody Order order){
        Order ord = orderService.updateOrderById(orderId, order);
        return ResponseEntity.status(200).body(ord);
    }

    @DeleteMapping("/delete/order/{orderId}")
    public ResponseEntity<String> deleteById(@PathVariable String orderId){
        boolean del = orderService.deleteOrderById(orderId);
        if(del){
            return ResponseEntity.status(200).body("Order ID " + orderId + " cancelled successfully");
        }
        else{
            return ResponseEntity.status(404).body("Order with Id" + orderId + " not found");
        }
    }
}
