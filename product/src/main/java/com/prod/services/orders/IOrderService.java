package com.prod.services.orders;

import com.prod.models.orders.Order;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public interface IOrderService {
    //create
    Order createOrder(Order order);
    //get
    Optional<Order> getOrderById(int id);
    List<Order> getOrders();
    List<Order> getOrdersByUserId(int userId);
    List<Order> getOrdersByStatus(String orderStatus);
    List<Order> getOrdersByDate(LocalDateTime dateTime);
    List<Order> getOrdersByTotalGreaterThan(long min);
    List<Order> getOrdersByTotalLessThan(long max);
    List<Order> getOrdersByTotalBetween(long min, long max);
}
