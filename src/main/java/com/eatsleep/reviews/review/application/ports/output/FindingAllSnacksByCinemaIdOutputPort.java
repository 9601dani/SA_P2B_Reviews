package com.eatsleep.reviews.review.application.ports.output;

import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAllSnacksByCinemaIdOutputPort {
    List<TargetTypeReviewsDomainEntity> findAllSnacksByCinemaId(UUID cinemaId);
}
