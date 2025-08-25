package com.graphQl.order.graphQl_order.service;

import com.graphQl.order.graphQl_order.entity.Order;

import java.util.List;

public interface OrderService {

    Order getUser(String id);

    List<Order> geAllUsers();
}
