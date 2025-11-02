package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.review.application.ports.input.ListAllRoomsReviewsByCinemaIdInputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllRoomsByCinemaIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.ListAllUserCustomersOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class ListAllRoomsReviewsByCinemaIdUseCase implements ListAllRoomsReviewsByCinemaIdInputPort {

    private final FindingAllReviewsByTargetsIdsOutputPort findingAllReviewsByTargetsIdsOutputPort;
    private final FindingAllRoomsByCinemaIdOutputPort findingAllRoomsByCinemaIdOutputPort;
    private final ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;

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

        // return list empy if no reviews
        if (reviews.isEmpty()) {
            return new ArrayList<>();
        }

        // fetch users to assign user names to reviews
        List<UserResponseDto> users = listAllUserCustomersOutputPort.listAllCustomers();

        Map<UUID, String> userNameById = users.stream()
                .collect(Collectors.toMap(UserResponseDto::id, UserResponseDto::fullName));

        for (ReviewDomainEntity review : reviews) {
            String userName = userNameById.get(review.getUserId());
            if (userName != null) {
                review.setUserName(userName);
            }
        }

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
