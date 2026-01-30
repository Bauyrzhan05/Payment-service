package org.example.paymentservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.paymentservice.entity.OrderEvent;
import org.example.paymentservice.repository.OrderEventRepo;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@EnableKafka
@Configuration
@RequiredArgsConstructor
public class PaymentConsumer {

    private final OrderEventRepo orderEventRepo;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @Transactional
    @KafkaListener(topics = "order-created", groupId = "payment-service-group")
    public void listen(OrderEvent orderEvent){
       log.info("Received order paid event: {}", orderEvent);

       var orderId = orderEvent.getOrderId();
       var found = orderEventRepo.findByOrderId(orderId);
       if (found.isPresent()){
           log.info("found order payment was already have: order:={}", found.get());
           return;
       }

       var entity = new OrderEvent();

       entity.setOrderId(orderId);
       entity.setUserId(orderEvent.getUserId());
       entity.setTotalPrice(orderEvent.getTotalPrice());
       entity.setStatus("PAID");
       entity.setCourierName("Bauyrzhan");
       entity.setCreatedAt(LocalDateTime.now());

        orderEventRepo.save(entity);
//       send to order consumer
       kafkaTemplate.send("payment-success", orderId.toString(), entity);

       log.info("successful saved order payment: order={}", entity);

    }

}
