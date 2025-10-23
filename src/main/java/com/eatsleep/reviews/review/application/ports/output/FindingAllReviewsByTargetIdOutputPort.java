package com.eatsleep.reviews.review.application.ports.output;

import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAllReviewsByTargetIdOutputPort {

    List<ReviewDomainEntity> findAllReviewsByTargetId(UUID targetId);
}
