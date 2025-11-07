package com.eatsleep.reviews.review.application.usecase.deletereview;

import com.eatsleep.reviews.common.application.exception.EntityNotFount;
import com.eatsleep.reviews.review.application.ports.output.DeleteReviewByIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingReviewByIdOutputPort;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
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

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteReviewByIdUseCaseTest {


    private static final UUID REVIEW_ID = UUID.randomUUID();

    @Mock
    private DeleteReviewByIdOutputPort deleteReviewByIdOutputPort;

    @Mock
    private FindingReviewByIdOutputPort findingReviewByIdOutputPort;

    @InjectMocks
    private DeleteReviewByIdUseCase deleteReviewByIdUseCase;


    @Test
    @DisplayName("Debe eliminar un review cuando existe (BDD)")
    void shouldDeleteReviewWhenExists() {
        // ---------- Given ----------
        ReviewDomainEntity mockReview = mock(ReviewDomainEntity.class);

        given(findingReviewByIdOutputPort.findById(REVIEW_ID))
                .willReturn(Optional.of(mockReview));

        // ---------- When ----------
        deleteReviewByIdUseCase.deleteReviewById(REVIEW_ID);

        // ---------- Then ----------
        then(deleteReviewByIdOutputPort)
                .should(times(1))
                .deleteReviewById(REVIEW_ID);
    }

    @Test
    @DisplayName("Debe lanzar EntityNotFount cuando el review no existe (BDD)")
    void shouldThrowExceptionWhenReviewDoesNotExist() {
        // ---------- Given ----------
        given(findingReviewByIdOutputPort.findById(REVIEW_ID))
                .willReturn(Optional.empty());

        // ---------- When / Then ----------
        assertThatThrownBy(() ->
                deleteReviewByIdUseCase.deleteReviewById(REVIEW_ID)
        )
                .isInstanceOf(EntityNotFount.class)
                .hasMessage("Review no encontrado para eliminar");

        then(deleteReviewByIdOutputPort)
                .shouldHaveNoInteractions();
    }
}
