package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllSnacksByCinemaIdOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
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
class ListAllSnacksReviewsByCinemaIdUseCaseTest {

    private static final UUID CINEMA_ID = UUID.randomUUID();
    private static final UUID SNACK_1_ID = UUID.randomUUID();
    private static final UUID SNACK_2_ID = UUID.randomUUID();

    private static final UUID USER_1_ID = UUID.randomUUID();
    private static final UUID USER_2_ID = UUID.randomUUID();

    @Mock
    private FindingAllReviewsByTargetsIdsOutputPort findingAllReviewsByTargetsIdsOutputPort;

    @Mock
    private FindingAllSnacksByCinemaIdOutputPort findingAllSnacksByCinemaIdOutputPort;

    @InjectMocks
    private ListAllSnacksReviewsByCinemaIdUseCase listAllSnacksReviewsByCinemaIdUseCase;

    @Test
    @DisplayName("Debe agrupar reviews por snack correctamente (BDD)")
    void shouldGroupReviewsBySnack() {

        // ---------- Given ----------
        TargetTypeReviewsDomainEntity snack1 =
                new TargetTypeReviewsDomainEntity(SNACK_1_ID, "Popcorn", "img1.jpg", ReviewTargetType.SNACK);

        TargetTypeReviewsDomainEntity snack2 =
                new TargetTypeReviewsDomainEntity(SNACK_2_ID, "Nachos", "img2.jpg", ReviewTargetType.SNACK);

        given(findingAllSnacksByCinemaIdOutputPort.findAllSnacksByCinemaId(CINEMA_ID))
                .willReturn(List.of(snack1, snack2));

        ReviewDomainEntity review1 = new ReviewDomainEntity(
                UUID.randomUUID(), USER_1_ID, SNACK_1_ID,
                ReviewTargetType.SNACK, "Muy rico", 5,
                "Perfectos", Instant.now(), Instant.now()
        );

        ReviewDomainEntity review2 = new ReviewDomainEntity(
                UUID.randomUUID(), USER_2_ID, SNACK_2_ID,
                ReviewTargetType.SNACK, "Regular", 3,
                "Normales", Instant.now(), Instant.now()
        );

        given(findingAllReviewsByTargetsIdsOutputPort.findingAllReviewsByTargetsIdsOutputPort(
                List.of(SNACK_1_ID, SNACK_2_ID),
                ReviewTargetType.SNACK
        )).willReturn(List.of(review1, review2));

        // ---------- When ----------
        List<TargetTypeReviewsDomainEntity> result =
                listAllSnacksReviewsByCinemaIdUseCase.listAllSnacksReviewsByCinema(CINEMA_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(2);

        // Snack 1
        assertThat(result.get(0).getReviews()).hasSize(1);
        assertThat(result.get(0).getReviews().get(0).getTargetId()).isEqualTo(SNACK_1_ID);

        // Snack 2
        assertThat(result.get(1).getReviews()).hasSize(1);
        assertThat(result.get(1).getReviews().get(0).getTargetId()).isEqualTo(SNACK_2_ID);
    }


    @Test
    @DisplayName("Debe asignar listas vacías cuando no hay reviews")
    void shouldReturnEmptyReviewsWhenNoReviewsFound() {

        // ---------- Given ----------
        TargetTypeReviewsDomainEntity snack1 =
                new TargetTypeReviewsDomainEntity(SNACK_1_ID, "Popcorn", "img1.jpg", ReviewTargetType.SNACK);

        given(findingAllSnacksByCinemaIdOutputPort.findAllSnacksByCinemaId(CINEMA_ID))
                .willReturn(List.of(snack1));

        given(findingAllReviewsByTargetsIdsOutputPort.findingAllReviewsByTargetsIdsOutputPort(
                List.of(SNACK_1_ID),
                ReviewTargetType.SNACK
        )).willReturn(List.of());

        // ---------- When ----------
        List<TargetTypeReviewsDomainEntity> result =
                listAllSnacksReviewsByCinemaIdUseCase.listAllSnacksReviewsByCinema(CINEMA_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getReviews()).isEmpty();
    }
}
