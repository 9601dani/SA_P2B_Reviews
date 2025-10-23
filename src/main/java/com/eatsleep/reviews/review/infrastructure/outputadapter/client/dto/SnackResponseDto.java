package com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder(toBuilder = true)
public record SnackResponseDto(
        UUID id,
        UUID cinemaId,
        String imageUrl,
        String name,
        BigDecimal price,
        BigDecimal cost,
        String description,
        Boolean active,
        Instant createdAt,
        Instant updatedAt
) {
}
