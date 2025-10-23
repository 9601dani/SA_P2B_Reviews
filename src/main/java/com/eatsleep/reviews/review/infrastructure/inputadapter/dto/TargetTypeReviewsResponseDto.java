package com.eatsleep.reviews.review.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder(toBuilder = true)
public record TargetTypeReviewsResponseDto(
        UUID id,
        String name,
        String imageUrl,
        String targetType,
        List<ReviewResponseDto> reviews
) {
}
