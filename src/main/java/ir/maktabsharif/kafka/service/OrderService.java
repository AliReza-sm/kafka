package ir.maktabsharif.kafka.service;

import ir.maktabsharif.kafka.dto.CreateOrderRequest;
import ir.maktabsharif.kafka.dto.OrderResponseDto;
import ir.maktabsharif.kafka.entity.Order;
import ir.maktabsharif.kafka.entity.User;
import ir.maktabsharif.kafka.events.OrderPlacedEvent;
import ir.maktabsharif.kafka.producer.OrderEventProducer;
import ir.maktabsharif.kafka.repository.OrderRepository;
import ir.maktabsharif.kafka.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderEventProducer orderEventProducer;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository, OrderEventProducer orderEventProducer) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.orderEventProducer = orderEventProducer;
    }

    @Transactional
    public OrderResponseDto placeOrder(Long userId, CreateOrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));

        Order order = new Order();
        order.setUser(user);
        order.setProduct(request.getProduct());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");

        Order savedOrder = orderRepository.save(order);
        OrderResponseDto orderResponseDto = mapToOrderResponseDto(savedOrder);
        OrderPlacedEvent event = new OrderPlacedEvent(
                savedOrder.getId(),
                user.getId(),
                savedOrder.getProduct(),
                savedOrder.getQuantity(),
                savedOrder.getPrice()
        );

        orderEventProducer.sendOrderPlacedEvent(event);

        return orderResponseDto;
    }

    private OrderResponseDto mapToOrderResponseDto(Order order) {
        OrderResponseDto orderResponseDto = new OrderResponseDto();
        orderResponseDto.setOrderId(order.getId());
        orderResponseDto.setUserId(order.getUser().getId());
        orderResponseDto.setProduct(order.getProduct());
        orderResponseDto.setQuantity(order.getQuantity());
        orderResponseDto.setPrice(order.getPrice());
        return orderResponseDto;
    }
}