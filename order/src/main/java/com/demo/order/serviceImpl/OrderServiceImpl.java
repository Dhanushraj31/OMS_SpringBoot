package com.demo.order.serviceImpl;


import com.demo.order.enumurator.OrderStatus;
import com.demo.order.model.Order;
import com.demo.order.repository.OrderRepo;
import com.demo.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;

    @Override
    public Order placeOrder(Order order) {
        order.setOrderStatus(OrderStatus.CONFIRMED);
        return orderRepo.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    @Override
    public Order getOrderById(String orderId) {
        return orderRepo.findById(orderId).orElse(null);
    }

    @Override
    public Order updateOrderById(String orderId, Order order) {
        return null;
    }

    @Override
    public boolean deleteOrderById(String orderId) {
        if(orderRepo.existsById(orderId)){
            orderRepo.deleteById(orderId);
            return true;
        }
        return false;
    }
}
