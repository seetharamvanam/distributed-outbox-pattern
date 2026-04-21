package com.seetharam.distributed_outbox_pattern.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record OrderResponseDTO(
        UUID id,
        String transactionId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
