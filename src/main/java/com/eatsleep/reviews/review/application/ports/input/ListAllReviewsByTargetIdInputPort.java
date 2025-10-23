package com.eatsleep.reviews.review.application.ports.input;

import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllReviewsByTargetIdInputPort {
    List<ReviewDomainEntity> listAllReviewsByTargetId(UUID targetId);
}
