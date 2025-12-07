package dev.lucasaragao.ordersmessagingservice.repository;

import dev.lucasaragao.ordersmessagingservice.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}