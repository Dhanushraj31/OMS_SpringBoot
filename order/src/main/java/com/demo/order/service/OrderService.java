package com.demo.order.service;

import com.demo.order.model.Order;

import java.util.List;

public interface OrderService {

    public Order placeOrder(Order order);
    public List<Order> getAllOrders();
    public Order getOrderById(String orderId);
    public Order updateOrderById(String orderId, Order order);
    public boolean deleteOrderById(String orderId);

}
