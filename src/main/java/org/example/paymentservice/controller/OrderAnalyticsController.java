package org.example.paymentservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.paymentservice.entity.OrderAnalytics;
import org.example.paymentservice.repository.OrderAnalyticsRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("api/analytics")
@RequiredArgsConstructor
public class OrderAnalyticsController {

    private final OrderAnalyticsRepo orderAnalyticsRepo;

    @PostMapping
    public ResponseEntity<?> createOrderAnalytics(@RequestBody OrderAnalytics orderAnalytics){
        return new ResponseEntity<>(orderAnalyticsRepo.save(orderAnalytics), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(orderAnalyticsRepo.findAll(), HttpStatus.OK);
    }

}
