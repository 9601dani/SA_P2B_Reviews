package com.eatsleep.reviews.review.application.ports.output;

import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;

public interface StoringReviewOutputPort {
    ReviewDomainEntity save(ReviewDomainEntity reviewDomainEntity);
}
