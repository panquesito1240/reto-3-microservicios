package com.ntt.logistics.order.output.adapter;

import com.ntt.logistics.order.core.model.Order;
import com.ntt.logistics.order.core.port.out.OrderRepositoryPort;
import com.ntt.logistics.order.output.database.entity.OrderEntity;
import com.ntt.logistics.order.output.database.repository.SpringDataOrderRepository;
import com.ntt.logistics.order.output.mappers.OrderOutputMapper;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {
    private final SpringDataOrderRepository repository;

    public OrderRepositoryAdapter(SpringDataOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity entity = OrderOutputMapper.toEntity(order);
        return OrderOutputMapper.toDomain(repository.save(entity));
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return repository.findById(id).map(OrderOutputMapper::toDomain);
    }

    @Override
    public List<Order> findAll() {
        return repository.findAll().stream().map(OrderOutputMapper::toDomain).toList();
    }
}
