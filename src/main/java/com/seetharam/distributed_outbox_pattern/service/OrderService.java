package com.seetharam.distributed_outbox_pattern.service;

import com.seetharam.distributed_outbox_pattern.dto.OrderRequestDTO;
import com.seetharam.distributed_outbox_pattern.dto.OrderResponseDTO;
import com.seetharam.distributed_outbox_pattern.entity.OrderEntity;
import com.seetharam.distributed_outbox_pattern.entity.OutBoxEntity;
import com.seetharam.distributed_outbox_pattern.repository.OrderRepository;
import com.seetharam.distributed_outbox_pattern.repository.OutBoxRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class OrderService {

    private OrderRepository orderRepository;
    private OutBoxRepository outBoxRepository;
    private ObjectMapper objectMapper;

    public OrderService(OrderRepository orderRepository, OutBoxRepository outBoxRepository, ObjectMapper objectMapper) {
        this.orderRepository = orderRepository;
        this.outBoxRepository = outBoxRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO orderRequestDTO) {
        try {
            OrderEntity neworder = OrderEntity.builder()
                    .productID(orderRequestDTO.productId())
                    .location(orderRequestDTO.location())
                    .orderDate(orderRequestDTO.orderDate())
                    .createdAt(LocalDateTime.now()).build();
            OrderEntity savedOrder = orderRepository.save(neworder);
            OutBoxEntity outboxEntity = OutBoxEntity.builder().eventType("orderPlaced")
                    .payload(objectMapper.writeValueAsString(savedOrder)).build();
            outBoxRepository.save(outboxEntity);

            return new OrderResponseDTO(savedOrder.getId(), generateTransactionId(), savedOrder.getCreatedAt(),
                    savedOrder.getUpdatedAt());
        } catch (Exception e) {
            throw new RuntimeException(e.getStackTrace().toString());
        }
    }


    private String generateTransactionId(){
        return UUID.randomUUID().toString();
    }
}
