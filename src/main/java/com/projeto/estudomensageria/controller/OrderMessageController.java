package com.projeto.estudomensageria.controller;

import com.projeto.estudomensageria.messaging.OrderCreatedEvent;
import com.projeto.estudomensageria.service.OrderMessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class OrderMessageController {

    private final OrderMessageService orderMessageService;

    public OrderMessageController(OrderMessageService orderMessageService) {
        this.orderMessageService = orderMessageService;
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderCreatedEvent>> getConsumedOrders() {
        return ResponseEntity.ok(orderMessageService.getConsumedMessages());
    }

    @GetMapping("/orders/count")
    public ResponseEntity<Map<String, Integer>> getConsumedOrdersCount() {
        int count = orderMessageService.getConsumedMessages().size();
        return ResponseEntity.ok(Map.of("count", count));
    }
}
