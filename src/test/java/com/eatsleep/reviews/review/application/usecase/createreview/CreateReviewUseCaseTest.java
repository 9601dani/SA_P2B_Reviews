package com.eatsleep.reviews.review.application.usecase.createreview;

import com.eatsleep.reviews.review.application.ports.output.StoringReviewOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;


import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class CreateReviewUseCaseTest {


    private static final UUID USER_ID = UUID.randomUUID();
    private static final String USERNAME = "Elvis Tester";
    private static final UUID TARGET_ID = UUID.randomUUID();
    private static final ReviewTargetType TARGET_TYPE = ReviewTargetType.MOVIE;
    private static final String TITLE = "Buena película";
    private static final int RATING = 4;
    private static final String COMMENT = "Muy recomendable";

    @Mock
    private StoringReviewOutputPort storingReviewOutputPort;

    @InjectMocks
    private CreateReviewUseCase createReviewUseCase;



    @Test
    @DisplayName("Debería guardar un review correctamente usando el DTO (BDD Style)")
    void shouldSaveReviewSuccessfully() {
        // ---------- Given ----------
        CreateReviewDto dto = new CreateReviewDto(
                USER_ID,
                USERNAME,
                TARGET_ID,
                TARGET_TYPE,
                TITLE,
                RATING,
                COMMENT
        );

        ReviewDomainEntity expectedDomain = dto.toDomain();

        given(storingReviewOutputPort.save(any(ReviewDomainEntity.class)))
                .willReturn(expectedDomain);

        // ---------- When ----------
        ReviewDomainEntity result = createReviewUseCase.save(dto);

        // ---------- Then ----------
        ArgumentCaptor<ReviewDomainEntity> captor =
                ArgumentCaptor.forClass(ReviewDomainEntity.class);

        then(storingReviewOutputPort).should(times(1)).save(captor.capture());

        ReviewDomainEntity capturedDomain = captor.getValue();

        assertThat(capturedDomain.getUserId()).isEqualTo(USER_ID);
        assertThat(capturedDomain.getTargetId()).isEqualTo(TARGET_ID);
        assertThat(capturedDomain.getTargetType()).isEqualTo(TARGET_TYPE);
        assertThat(capturedDomain.getTitle()).isEqualTo(TITLE);
        assertThat(capturedDomain.getRating()).isEqualTo(RATING);
        assertThat(capturedDomain.getComment()).isEqualTo(COMMENT);
        assertThat(capturedDomain.getUserName()).isEqualTo(USERNAME);

        assertThat(result).isEqualTo(expectedDomain);
    }
}
