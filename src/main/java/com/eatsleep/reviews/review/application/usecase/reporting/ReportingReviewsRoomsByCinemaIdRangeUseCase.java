package com.eatsleep.reviews.review.application.usecase.reporting;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.review.application.ports.input.ReportingReviewsRoomsByCinemaIdRangeInputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsRangeOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllRoomsByCinemaIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.ListAllUserCustomersOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class ReportingReviewsRoomsByCinemaIdRangeUseCase implements ReportingReviewsRoomsByCinemaIdRangeInputPort {

    private final FindingAllReviewsByTargetsIdsRangeOutputPort FindingAllReviewsByTargetsIdsRangeOutputPort;
    private final FindingAllRoomsByCinemaIdOutputPort findingAllRoomsByCinemaIdOutputPort;
    private final ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;


    @Override
    public List<TargetTypeReviewsDomainEntity> reportingReviewsRoomsByCinemaIdRange(ReportingRangeDto dto) {
        // list of room IDs
        List<TargetTypeReviewsDomainEntity> rooms = findingAllRoomsByCinemaIdOutputPort.findAllByCinemaId(dto.getTargetId());
        List<UUID> roomsId = rooms.stream()
                .map(TargetTypeReviewsDomainEntity::getId)
                .toList();

        // convertir localdate a instant
        Instant startDate = dto.getStartDate().atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant endDate = dto.getEndDate().atStartOfDay(ZoneOffset.UTC).toInstant();

        // fetch reviews by room IDs in date range
        List<ReviewDomainEntity> reviews = FindingAllReviewsByTargetsIdsRangeOutputPort
                .findAllByTargetIdsAndTargetTypeAndCreatedAtRange(roomsId, ReviewTargetType.ROOM, startDate, endDate);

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

        for (TargetTypeReviewsDomainEntity room : rooms) {
            List<ReviewDomainEntity> reviewsByRoom = reviews.stream()
                    .filter(review -> review.getTargetId().equals(room.getId()))
                    .toList();
            room.setReviews(reviewsByRoom);
        }

        return rooms;
    }
}
