package com.graphQl.order.graphQl_order.controller;


import com.graphQl.order.graphQl_order.entity.Order;
import com.graphQl.order.graphQl_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class OrderController {

    @Autowired
    OrderService orderService;

    @QueryMapping("allOrder")
    public List<Order> getAllUser(){
        return orderService.geAllUsers();
    }

    @QueryMapping("getOrder")
    public Order getUser(@PathVariable String id) {
        return orderService.getUser(id);
    }
}
