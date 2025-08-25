package com.graphQl.order.graphQl_order.repository;

import com.graphQl.order.graphQl_order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, String> {
}
