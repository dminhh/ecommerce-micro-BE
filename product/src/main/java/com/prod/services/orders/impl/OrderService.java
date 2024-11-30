package com.prod.services.orders.impl;

import com.prod.JPARepositories.orders.OrderRepository;
import com.prod.models.orders.Order;
import com.prod.services.orders.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.prod.JPARepositories.orders.OrderRepository.Specs.*;

@Service
public class OrderService implements IOrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Override
    public Order createOrder(Order order) {
        if (order.getCreate_at() != order.getUpdate_at()) {
            order.setUpdate_at(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }

    @Override
    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {
        return orderRepository.findAll(byUserId(userId));
    }

    @Override
    public List<Order> getOrdersByStatus(String orderStatus) {
        return orderRepository.findAll(byStatus(orderStatus));
    }

    @Override
    public List<Order> getOrdersByDate(LocalDateTime dateTime) {
        return orderRepository.findAll(byOrderDate(dateTime));
    }

    @Override
    public List<Order> getOrdersByTotalGreaterThan(long min) {
        return orderRepository.findAll(byOrderTotalGreaterThan(min));
    }

    @Override
    public List<Order> getOrdersByTotalLessThan(long max) {
        return orderRepository.findAll(byOrderTotalLessThan(max));
    }

    @Override
    public List<Order> getOrdersByTotalBetween(long min, long max) {
        return orderRepository.findAll(byOrderInRange(min, max));
    }
}
