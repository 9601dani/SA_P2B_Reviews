package com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.mapper;

import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.entity.ReviewDBEntity;
import org.springframework.stereotype.Component;

@Component
public class ReviewsPersistenceMapper {

    public ReviewDomainEntity toDomainEntity(ReviewDBEntity dbEntity) {

        if (dbEntity == null) {
            return null;
        }

        return new ReviewDomainEntity(
            dbEntity.getId(), dbEntity.getUserId(),
            dbEntity.getTargetId(), dbEntity.getTargetType(),
            dbEntity.getTitle(), dbEntity.getRating(),
            dbEntity.getComment(), dbEntity.getCreatedAt(), dbEntity.getUpdatedAt());
    }

    public ReviewDBEntity toDbEntity(ReviewDomainEntity entity) {
        if (entity == null) { return  null; }

        return ReviewDBEntity.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .targetId(entity.getTargetId())
                .targetType(entity.getTargetType())
                .title(entity.getTitle())
                .rating(entity.getRating())
                .comment(entity.getComment())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
