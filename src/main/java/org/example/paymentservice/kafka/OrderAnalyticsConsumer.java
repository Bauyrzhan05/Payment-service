package org.example.paymentservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.paymentservice.entity.OrderAnalytics;
import org.example.paymentservice.entity.OrderEvent;
import org.example.paymentservice.repository.OrderAnalyticsRepo;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;

import java.time.LocalDateTime;

@Slf4j
@EnableKafka
@Configuration
@RequiredArgsConstructor
public class OrderAnalyticsConsumer {

    private final OrderAnalyticsRepo orderAnalyticsRepo;

    @KafkaListener(topics = "order-created", groupId = "analytics-group")
    public void orderCreatedListen(OrderEvent orderEvent) {

        OrderAnalytics analytics = new OrderAnalytics();

        analytics.setOrderId(orderEvent.getOrderId());
        analytics.setUserId(orderEvent.getUserId());
        analytics.setTotalPrice(orderEvent.getTotalPrice());
        analytics.setStatus("PAID");
        analytics.setCourierName("Bauyrzhan");
        analytics.setOrderCreatedAt(LocalDateTime.now());

        orderAnalyticsRepo.save(analytics);
        log.info("Saved to Elasticsearch: {}", analytics);
    }

}
