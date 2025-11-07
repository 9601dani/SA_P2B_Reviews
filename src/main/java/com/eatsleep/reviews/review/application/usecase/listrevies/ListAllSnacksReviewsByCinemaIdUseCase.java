package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.review.application.ports.input.ListAllSnacksReviewsByCinemaIdInputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllSnacksByCinemaIdOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class ListAllSnacksReviewsByCinemaIdUseCase implements ListAllSnacksReviewsByCinemaIdInputPort {

    private final FindingAllReviewsByTargetsIdsOutputPort findingAllReviewsByTargetsIdsOutputPort;
    private final FindingAllSnacksByCinemaIdOutputPort findingAllSnacksByCinemaIdOutputPort;

    @Override
    public List<TargetTypeReviewsDomainEntity> listAllSnacksReviewsByCinema(UUID cinemaId) {
        // list of room IDs
        List<TargetTypeReviewsDomainEntity> snacks = findingAllSnacksByCinemaIdOutputPort.findAllSnacksByCinemaId(cinemaId);
        List<UUID> roomsId = snacks.stream()
                .map(TargetTypeReviewsDomainEntity::getId)
                .toList();

        // fetch reviews by room IDs
        List<ReviewDomainEntity> reviews = findingAllReviewsByTargetsIdsOutputPort
                .findingAllReviewsByTargetsIdsOutputPort(roomsId, ReviewTargetType.SNACK);

        // assign reviews to each room
        for (TargetTypeReviewsDomainEntity snack : snacks) {
            List<ReviewDomainEntity> reviewsByRoom = reviews.stream()
                    .filter(review -> review.getTargetId().equals(snack.getId()))
                    .toList();
            snack.setReviews(reviewsByRoom);
        }

        return snacks;
    }
}
