package com.seetharam.distributed_outbox_pattern.dto;

import java.time.LocalDateTime;

public record OrderRequestDTO(
        String productId,
        String location,
        LocalDateTime orderDate
) {
}
