package com.graphQl.order.graphQl_order.service;

import com.graphQl.order.graphQl_order.entity.Order;
import com.graphQl.order.graphQl_order.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    OrderRepo orderRepo;

    @Override
    public Order getUser(String id) {
        return orderRepo.findById(id).orElseThrow(() -> new RuntimeException("User Not Found"));
    }

    @Override
    public List<Order> geAllUsers() {
        return orderRepo.findAll();
    }
}
