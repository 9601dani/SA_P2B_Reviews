package com.eatsleep.reviews.review.application.usecase.deletereview;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.common.application.exception.EntityNotFount;
import com.eatsleep.reviews.review.application.ports.input.DeleteReviewByIdInputPort;
import com.eatsleep.reviews.review.application.ports.output.DeleteReviewByIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingReviewByIdOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class DeleteReviewByIdUseCase implements DeleteReviewByIdInputPort {

    private final DeleteReviewByIdOutputPort deleteReviewByIdOutputPort;
    private final FindingReviewByIdOutputPort findingReviewByIdOutputPort;

    @Override
    public void deleteReviewById(UUID id) {

        if (findingReviewByIdOutputPort.findById(id).isEmpty()){
            throw new EntityNotFount("Review no encontrado para eliminar");
        }

        deleteReviewByIdOutputPort.deleteReviewById(id);

    }
}
