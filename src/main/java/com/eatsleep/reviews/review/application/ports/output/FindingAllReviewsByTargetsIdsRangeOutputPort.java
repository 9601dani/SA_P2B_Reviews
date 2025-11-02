package com.eatsleep.reviews.review.application.ports.output;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface FindingAllReviewsByTargetsIdsRangeOutputPort {
    List<ReviewDomainEntity> findAllByTargetIdsAndTargetTypeAndCreatedAtRange(List<UUID> targetIds, ReviewTargetType targetType,
                                                                     Instant startDate, Instant endDate);
}
