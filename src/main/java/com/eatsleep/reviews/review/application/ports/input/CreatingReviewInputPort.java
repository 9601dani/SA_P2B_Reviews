package com.eatsleep.reviews.review.application.ports.input;

import com.eatsleep.reviews.review.application.usecase.createreview.CreateReviewDto;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import jakarta.validation.Valid;

public interface CreatingReviewInputPort {
    ReviewDomainEntity save(@Valid CreateReviewDto dto);
}
