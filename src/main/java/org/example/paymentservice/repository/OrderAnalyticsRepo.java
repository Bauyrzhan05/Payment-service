package org.example.paymentservice.repository;

import org.example.paymentservice.entity.OrderAnalytics;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface OrderAnalyticsRepo extends ElasticsearchRepository<OrderAnalytics, String> {
}
