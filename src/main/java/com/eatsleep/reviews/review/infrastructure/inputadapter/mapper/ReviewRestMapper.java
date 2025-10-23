package com.eatsleep.reviews.review.infrastructure.inputadapter.mapper;

import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.ReviewResponseDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.TargetTypeReviewsResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReviewRestMapper {

    public TargetTypeReviewsResponseDto toTargetTypeReviewsResponseDto(TargetTypeReviewsDomainEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return TargetTypeReviewsResponseDto.builder()
                .id(domainEntity.getId())
                .name(domainEntity.getName())
                .imageUrl(domainEntity.getImageUrl())
                .targetType(domainEntity.getTargetType().name())
                .reviews(toReviewResponseDtoList(domainEntity.getReviews()))
                .build();
    }

    private List<ReviewResponseDto> toReviewResponseDtoList(List<ReviewDomainEntity> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return List.of();
        }

        return reviews.stream()
                .map(this::toReviewResponseDto)
                .toList();
    }

    public ReviewResponseDto toReviewResponseDto(ReviewDomainEntity domain) {
        if (domain == null) {
            return null;
        }

        return ReviewResponseDto.builder()
                .id(domain.getId())
                .userId(domain.getUserId())
                .targetId(domain.getTargetId())
                .targetType(domain.getTargetType().name())
                .title(domain.getTitle())
                .rating(domain.getRating())
                .comment(domain.getComment())
                .userName(domain.getUserName())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}

