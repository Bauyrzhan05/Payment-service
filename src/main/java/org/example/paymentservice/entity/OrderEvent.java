package org.example.paymentservice.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "order-events")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {

    @Id
    private String id;

    private Long orderId;
    private Long userId;
    private int totalPrice;
    private String courierName;
    private String status;
    private LocalDateTime createdAt;
}
