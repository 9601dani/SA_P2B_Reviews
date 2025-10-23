package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.review.application.ports.input.ListAllRoomsReviewsByCinemaIdInputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllRoomsByCinemaIdOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class ListAllRoomsReviewsByCinemaIdUseCase implements ListAllRoomsReviewsByCinemaIdInputPort {

    private final FindingAllReviewsByTargetsIdsOutputPort findingAllReviewsByTargetsIdsOutputPort;
    private final FindingAllRoomsByCinemaIdOutputPort findingAllRoomsByCinemaIdOutputPort;

    @Override
    public List<TargetTypeReviewsDomainEntity> listAllRoomsReviewsByCinemaId(UUID cinemaId) {
        // list of room IDs
        List<TargetTypeReviewsDomainEntity> rooms = findingAllRoomsByCinemaIdOutputPort.findAllByCinemaId(cinemaId);
        List<UUID> roomsId = rooms.stream()
                .map(TargetTypeReviewsDomainEntity::getId)
                .toList();

        // fetch reviews by room IDs
        List<ReviewDomainEntity> reviews = findingAllReviewsByTargetsIdsOutputPort
                .findingAllReviewsByTargetsIdsOutputPort(roomsId, ReviewTargetType.ROOM);

        // assign reviews to each room
        for (TargetTypeReviewsDomainEntity room : rooms) {
            List<ReviewDomainEntity> reviewsByRoom = reviews.stream()
                    .filter(review -> review.getTargetId().equals(room.getId()))
                    .toList();
            room.setReviews(reviewsByRoom);
        }

        return rooms;
    }
}
