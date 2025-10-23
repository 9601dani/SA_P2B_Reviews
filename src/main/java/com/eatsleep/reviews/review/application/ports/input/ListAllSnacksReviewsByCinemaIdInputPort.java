package com.eatsleep.reviews.review.application.ports.input;

import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllSnacksReviewsByCinemaIdInputPort {
    List<TargetTypeReviewsDomainEntity> listAllSnacksReviewsByCinema(UUID cinemaId);
}
