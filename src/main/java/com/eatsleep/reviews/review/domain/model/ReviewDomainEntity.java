package com.eatsleep.reviews.review.domain.model;

import com.eatsleep.reviews.common.domain.annotation.DomainEntity;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@DomainEntity
@Getter
public class ReviewDomainEntity {

    private UUID id;
    private UUID userId;
    private UUID targetId;
    private ReviewTargetType targetType;
    private String title;
    private int rating;
    private String comment;
    private Instant createdAt;
    private Instant updatedAt;
    @Setter
    private String userName;

    public ReviewDomainEntity(UUID id, UUID userId, UUID targetId, ReviewTargetType targetType, String title, int rating, String comment, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.targetId = targetId;
        this.targetType = targetType;
        this.title = title;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public ReviewDomainEntity(UUID userId, UUID targetId, ReviewTargetType targetType, String title, int rating, String comment) {
        this.userId = userId;
        this.targetId = targetId;
        this.targetType = targetType;
        this.title = title;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }
}
