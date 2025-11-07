package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllRoomsByCinemaIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.ListAllUserCustomersOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class ListAllRoomsReviewsByCinemaIdUseCaseTest {

    private static final UUID CINEMA_ID = UUID.randomUUID();
    private static final UUID ROOM_1_ID = UUID.randomUUID();
    private static final UUID ROOM_2_ID = UUID.randomUUID();

    private static final UUID USER_1_ID = UUID.randomUUID();
    private static final UUID USER_2_ID = UUID.randomUUID();

    private static final String USER_1_NAME = "Carlos Ruiz";
    private static final String USER_2_NAME = "María López";

    @Mock
    private FindingAllReviewsByTargetsIdsOutputPort findingAllReviewsByTargetsIdsOutputPort;

    @Mock
    private FindingAllRoomsByCinemaIdOutputPort findingAllRoomsByCinemaIdOutputPort;

    @Mock
    private ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;

    @InjectMocks
    private ListAllRoomsReviewsByCinemaIdUseCase listAllRoomsReviewsByCinemaIdUseCase;


    @Test
    @DisplayName("Debe agrupar reviews por room y asignar nombres de usuario (BDD)")
    void shouldGroupReviewsByRoomAndAssignUserNames() {

        // ---------- Given ----------
        TargetTypeReviewsDomainEntity room1 = new TargetTypeReviewsDomainEntity(
                ROOM_1_ID, "Sala 1", "img1.jpg", ReviewTargetType.ROOM);

        TargetTypeReviewsDomainEntity room2 = new TargetTypeReviewsDomainEntity(
                ROOM_2_ID, "Sala 2", "img2.jpg", ReviewTargetType.ROOM);

        given(findingAllRoomsByCinemaIdOutputPort.findAllByCinemaId(CINEMA_ID))
                .willReturn(List.of(room1, room2));

        ReviewDomainEntity review1 = new ReviewDomainEntity(
                UUID.randomUUID(), USER_1_ID, ROOM_1_ID,
                ReviewTargetType.ROOM, "Excelente", 5,
                "Muy buena sala", Instant.now(), Instant.now()
        );

        ReviewDomainEntity review2 = new ReviewDomainEntity(
                UUID.randomUUID(), USER_2_ID, ROOM_2_ID,
                ReviewTargetType.ROOM, "Buena", 4,
                "Todo bien", Instant.now(), Instant.now()
        );

        given(findingAllReviewsByTargetsIdsOutputPort.findingAllReviewsByTargetsIdsOutputPort(
                List.of(ROOM_1_ID, ROOM_2_ID), ReviewTargetType.ROOM
        )).willReturn(List.of(review1, review2));

        UserResponseDto user1 = new UserResponseDto(USER_1_ID, "carlos@mail.com", "CLIENT", USER_1_NAME, true);
        UserResponseDto user2 = new UserResponseDto(USER_2_ID, "maria@mail.com", "CLIENT", USER_2_NAME, true);

        given(listAllUserCustomersOutputPort.listAllCustomers())
                .willReturn(List.of(user1, user2));

        // ---------- When ----------
        List<TargetTypeReviewsDomainEntity> result =
                listAllRoomsReviewsByCinemaIdUseCase.listAllRoomsReviewsByCinemaId(CINEMA_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(2);

        // Room 1
        List<ReviewDomainEntity> room1Reviews = result.get(0).getReviews();
        assertThat(room1Reviews).hasSize(1);
        assertThat(room1Reviews.get(0).getUserName()).isEqualTo(USER_1_NAME);

        // Room 2
        List<ReviewDomainEntity> room2Reviews = result.get(1).getReviews();
        assertThat(room2Reviews).hasSize(1);
        assertThat(room2Reviews.get(0).getUserName()).isEqualTo(USER_2_NAME);
    }


    @Test
    @DisplayName("Debe devolver lista vacía cuando no hay reviews para los rooms")
    void shouldReturnEmptyListWhenNoReviews() {

        // ---------- Given ----------
        TargetTypeReviewsDomainEntity room1 = new TargetTypeReviewsDomainEntity(
                ROOM_1_ID, "Sala 1", "img1.jpg", ReviewTargetType.ROOM);

        given(findingAllRoomsByCinemaIdOutputPort.findAllByCinemaId(CINEMA_ID))
                .willReturn(List.of(room1));

        given(findingAllReviewsByTargetsIdsOutputPort.findingAllReviewsByTargetsIdsOutputPort(
                List.of(ROOM_1_ID), ReviewTargetType.ROOM
        )).willReturn(List.of());

        // ---------- When ----------
        List<TargetTypeReviewsDomainEntity> result =
                listAllRoomsReviewsByCinemaIdUseCase.listAllRoomsReviewsByCinemaId(CINEMA_ID);

        // ---------- Then ----------
        assertThat(result).isEmpty();
    }


    @Test
    @DisplayName("Debe dejar userName en null cuando no existe el usuario")
    void shouldLeaveUserNameNullWhenUserNotFound() {

        // ---------- Given ----------
        TargetTypeReviewsDomainEntity room1 = new TargetTypeReviewsDomainEntity(
                ROOM_1_ID, "Sala 1", "img1.jpg", ReviewTargetType.ROOM);

        given(findingAllRoomsByCinemaIdOutputPort.findAllByCinemaId(CINEMA_ID))
                .willReturn(List.of(room1));

        ReviewDomainEntity review = new ReviewDomainEntity(
                UUID.randomUUID(), USER_2_ID, ROOM_1_ID,
                ReviewTargetType.ROOM, "Regular", 3,
                "X", Instant.now(), Instant.now()
        );

        given(findingAllReviewsByTargetsIdsOutputPort.findingAllReviewsByTargetsIdsOutputPort(
                List.of(ROOM_1_ID), ReviewTargetType.ROOM
        )).willReturn(List.of(review));

        // solo usuario 1 existe
        UserResponseDto user1 = new UserResponseDto(USER_1_ID, "carlos@mail.com", "CLIENT", USER_1_NAME, true);

        given(listAllUserCustomersOutputPort.listAllCustomers())
                .willReturn(List.of(user1));

        // ---------- When ----------
        List<TargetTypeReviewsDomainEntity> result =
                listAllRoomsReviewsByCinemaIdUseCase.listAllRoomsReviewsByCinemaId(CINEMA_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getReviews()).hasSize(1);
        assertThat(result.get(0).getReviews().get(0).getUserName()).isNull();
    }
}
