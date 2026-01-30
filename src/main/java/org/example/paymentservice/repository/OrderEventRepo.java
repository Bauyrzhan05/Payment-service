package org.example.paymentservice.repository;

import org.example.paymentservice.entity.OrderEvent;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface OrderEventRepo extends MongoRepository<OrderEvent, String> {
    Optional<Long> findByOrderId(Long orderId);
}
