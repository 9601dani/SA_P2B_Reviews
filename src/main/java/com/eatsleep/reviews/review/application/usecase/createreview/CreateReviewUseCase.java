package com.eatsleep.reviews.review.application.usecase.createreview;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.review.application.ports.input.CreatingReviewInputPort;
import com.eatsleep.reviews.review.application.ports.output.StoringReviewOutputPort;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

@UseCase
public class CreateReviewUseCase implements CreatingReviewInputPort {

    private final StoringReviewOutputPort storingReviewOutputPort;

    @Autowired
    public CreateReviewUseCase(StoringReviewOutputPort storingReviewOutputPort) {
        this.storingReviewOutputPort = storingReviewOutputPort;
    }


    @Override
    public ReviewDomainEntity save(CreateReviewDto dto) {
        return this.storingReviewOutputPort.save(dto.toDomain());
    }
}
