package org.academy.repository.impl;

import org.academy.entity.Order;
import org.academy.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public class OrderRepositoryImpl implements CrudRepository<Order, UUID> {

    @Override
    public boolean create(Order order) {
        return true;
    }

    @Override
    public Order getById(UUID orderId) {
        return null;
    }

    @Override
    public List<Order> getAll() {
        return List.of();
    }

    @Override
    public Order update(Order order) {
        return null;
    }

    @Override
    public Order delete(UUID orderId) {
        return null;
    }
}
