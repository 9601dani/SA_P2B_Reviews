package com.eatsleep.reviews.review.application.usecase.createreview;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateReviewDto {
    UUID userId;
    String userName;
    UUID targetId;
    ReviewTargetType targetType;
    String title;
    int rating;
    String comment;

    public ReviewDomainEntity toDomain() {
        ReviewDomainEntity review = new ReviewDomainEntity(
                UUID.fromString(userId.toString()),
                targetId,
                targetType,
                title,
                rating,
                comment
        );
        review.setUserName(userName);
        return review;
    }


}
