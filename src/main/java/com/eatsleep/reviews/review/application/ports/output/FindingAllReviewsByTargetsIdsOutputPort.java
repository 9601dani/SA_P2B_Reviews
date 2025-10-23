package com.eatsleep.reviews.review.application.ports.output;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAllReviewsByTargetsIdsOutputPort {
    List<ReviewDomainEntity> findingAllReviewsByTargetsIdsOutputPort(List<UUID> targetIds, ReviewTargetType targetType);
}
