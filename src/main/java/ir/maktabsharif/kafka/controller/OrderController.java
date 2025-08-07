package ir.maktabsharif.kafka.controller;

import ir.maktabsharif.kafka.dto.CreateOrderRequest;
import ir.maktabsharif.kafka.dto.OrderResponseDto;
import ir.maktabsharif.kafka.entity.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ir.maktabsharif.kafka.service.OrderService;

@RestController
@RequestMapping("/api/users/{userId}/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDto> placeOrder(@PathVariable Long userId, @RequestBody CreateOrderRequest request) {
        OrderResponseDto order = orderService.placeOrder(userId, request);
        return ResponseEntity.ok(order);
    }
}
