package edu.iug.food.order.controller;

import edu.iug.food.order.dto.OrderRequest;
import edu.iug.food.order.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final WebClient menuClient;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderController(@Value("${menu.service.url:http://menu-service:8081}") String menuUrl,
                           KafkaTemplate<String, String> kafkaTemplate) {
        this.menuClient = WebClient.create(menuUrl);
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest req) {
        double total = req.items().stream().mapToDouble(it -> 9.95 * it.quantity()).sum();

        String orderId = "o-" + UUID.randomUUID().toString().substring(0,8);
        String createdAt = Instant.now().toString();

        String event = String.format("{"eventType":"OrderCreated","orderId":"%s","customerId":"%s","restaurantId":"%s","totalAmount":%s,"createdAt":"%s"}",
                orderId, req.customerId(), req.restaurantId(), total, createdAt);

        kafkaTemplate.send("orders.created", orderId, event);

        OrderResponse resp = new OrderResponse(orderId, "PENDING", total, createdAt);
        return ResponseEntity.ok(resp);
    }
}
