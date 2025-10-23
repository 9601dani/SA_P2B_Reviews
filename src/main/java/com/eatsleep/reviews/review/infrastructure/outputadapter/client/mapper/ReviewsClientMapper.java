package com.eatsleep.reviews.review.infrastructure.outputadapter.client.mapper;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.RoomResponseDto;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.SnackResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ReviewsClientMapper {

    public TargetTypeReviewsDomainEntity toDomainTypeRoom(RoomResponseDto dto) {
        if (dto == null) {
            return null;
        }

        return new TargetTypeReviewsDomainEntity(dto.id(), dto.name(),
                dto.imageUrl(), ReviewTargetType.ROOM);
    }

    public TargetTypeReviewsDomainEntity toDomainTypeSnack(SnackResponseDto dto) {
        if (dto == null) {
            return null;
        }

        return new TargetTypeReviewsDomainEntity(dto.id(), dto.name(),
                dto.imageUrl(), ReviewTargetType.SNACK);
    }
}
