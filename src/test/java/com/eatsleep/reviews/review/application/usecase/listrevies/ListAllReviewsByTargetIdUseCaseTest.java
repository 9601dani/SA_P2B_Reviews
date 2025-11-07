package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.ListAllUserCustomersOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
class ListAllReviewsByTargetIdUseCaseTest {


    private static final UUID TARGET_ID = UUID.randomUUID();
    private static final UUID USER_ID_1 = UUID.randomUUID();
    private static final UUID USER_ID_2 = UUID.randomUUID();
    private static final String USER_NAME_1 = "Juan Pérez";
    private static final String USER_NAME_2 = "María López";

    @Mock
    private FindingAllReviewsByTargetIdOutputPort findingAllReviewsByTargetIdOutputPort;

    @Mock
    private ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;

    @InjectMocks
    private ListAllReviewsByTargetIdUseCase listAllReviewsByTargetIdUseCase;

    @Test
    @DisplayName("Debe asignar correctamente nombres de usuarios a las reviews (BDD)")
    void shouldAssignUserNamesToReviews() {

        // ---------- Given ----------
        UserResponseDto user1 = new UserResponseDto(
                USER_ID_1, "juan@mail.com", "CLIENT", USER_NAME_1, true);
        UserResponseDto user2 = new UserResponseDto(
                USER_ID_2, "maria@mail.com", "CLIENT", USER_NAME_2, true);

        given(listAllUserCustomersOutputPort.listAllCustomers())
                .willReturn(List.of(user1, user2));

        ReviewDomainEntity review1 = new ReviewDomainEntity(
                UUID.randomUUID(), USER_ID_1, TARGET_ID,
                ReviewTargetType.MOVIE, "Buena", 5, "Excelente película",
                Instant.now(), Instant.now()
        );

        ReviewDomainEntity review2 = new ReviewDomainEntity(
                UUID.randomUUID(), USER_ID_2, TARGET_ID,
                ReviewTargetType.MOVIE, "Regular", 3, "Pasable",
                Instant.now(), Instant.now()
        );

        given(findingAllReviewsByTargetIdOutputPort.findAllReviewsByTargetId(TARGET_ID))
                .willReturn(List.of(review1, review2));

        // ---------- When ----------
        List<ReviewDomainEntity> result = listAllReviewsByTargetIdUseCase.listAllReviewsByTargetId(TARGET_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(2);

        assertThat(result.get(0).getUserName()).isEqualTo(USER_NAME_1);
        assertThat(result.get(1).getUserName()).isEqualTo(USER_NAME_2);
    }


    @Test
    @DisplayName("No debe asignar nombre cuando el usuario no existe en la lista (BDD)")
    void shouldNotAssignUserNameIfUserDoesNotExist() {

        // ---------- Given ----------
        UserResponseDto existingUser = new UserResponseDto(
                USER_ID_1, "juan@mail.com", "CLIENT", USER_NAME_1, true);

        given(listAllUserCustomersOutputPort.listAllCustomers())
                .willReturn(List.of(existingUser));

        ReviewDomainEntity reviewWithoutUser = new ReviewDomainEntity(
                UUID.randomUUID(),
                USER_ID_2,  // NO EXISTE
                TARGET_ID,
                ReviewTargetType.MOVIE,
                "Mala",
                1,
                "No me gustó",
                Instant.now(),
                Instant.now()
        );

        given(findingAllReviewsByTargetIdOutputPort.findAllReviewsByTargetId(TARGET_ID))
                .willReturn(List.of(reviewWithoutUser));

        // ---------- When ----------
        List<ReviewDomainEntity> result = listAllReviewsByTargetIdUseCase.listAllReviewsByTargetId(TARGET_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(1);

        assertThat(result.get(0).getUserName()).isNull();
    }
}
