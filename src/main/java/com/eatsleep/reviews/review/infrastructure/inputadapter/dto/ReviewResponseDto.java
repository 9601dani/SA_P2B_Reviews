package com.eatsleep.reviews.review.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder(toBuilder = true)
public record ReviewResponseDto(
        UUID id,
        UUID userId,
        UUID targetId,
        String targetType,
        String title,
        int rating,
        String userName,
        String comment,
        Instant createdAt,
        Instant updatedAt
) {
}
