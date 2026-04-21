package com.seetharam.distributed_outbox_pattern.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record OutBoxResponseDTO(
        UUID id,
        String eventType,
        String payload,
        LocalDateTime publishedAt
) {
}
