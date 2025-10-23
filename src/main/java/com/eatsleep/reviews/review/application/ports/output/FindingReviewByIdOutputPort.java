package com.eatsleep.reviews.review.application.ports.output;

import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindingReviewByIdOutputPort {
    Optional<ReviewDomainEntity> findById(UUID id);
}
