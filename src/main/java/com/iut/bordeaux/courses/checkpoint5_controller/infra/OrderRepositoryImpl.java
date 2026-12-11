package com.iut.bordeaux.courses.checkpoint5_controller.infra;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.iut.bordeaux.courses.checkpoint5_controller.domain.Order;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final OrderJpaRepository jpaRepository;

    public OrderRepositoryImpl(OrderJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByProduct(String product) {
        return jpaRepository.existsByProduct(product);
    }

    @Override
    public List<Order> findAll() {
        return jpaRepository.findAll().stream().map(OrderRepositoryImpl::toDomain).toList();
    }

    @Override
    public void deleteByProduct(String product) {
        jpaRepository.deleteByProduct(product);
    }

    @Override
    public Order save(Order order) {
        OrderEntity saved = jpaRepository.save(new OrderEntity(order.getId(), order.getProduct(), order.getQuantity()));
        return toDomain(saved);
    }

    private static Order toDomain(OrderEntity entity) {
        return new Order(entity.getId(), entity.getProduct(), entity.getQuantity());
    }
}
