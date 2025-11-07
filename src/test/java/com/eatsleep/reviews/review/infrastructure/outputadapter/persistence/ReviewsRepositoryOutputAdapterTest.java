package com.eatsleep.reviews.review.infrastructure.outputadapter.persistence;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.entity.ReviewDBEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.mapper.ReviewsPersistenceMapper;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.repository.ReviewDBRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.time.Instant;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class ReviewsRepositoryOutputAdapterTest {


    private static final UUID REVIEW_ID = UUID.randomUUID();
    private static final UUID USER_ID = UUID.randomUUID();
    private static final UUID TARGET_ID = UUID.randomUUID();
    private static final ReviewTargetType TARGET_TYPE = ReviewTargetType.MOVIE;

    private static final Instant CREATED = Instant.now();
    private static final Instant UPDATED = Instant.now();

    @Mock
    private ReviewDBRepository reviewDBRepository;

    @Mock
    private ReviewsPersistenceMapper reviewsPersistenceMapper;

    @InjectMocks
    private ReviewsRepositoryOutputAdapter adapter;



    @Test
    @DisplayName("findingAllReviewsByTargetsIdsOutputPort debe mapear y retornar lista de dominios")
    void findingAllReviewsByTargetsIdsOutputPort_shouldMapAndReturn() {

        // ---------- Given ----------
        ReviewDBEntity dbEntity = ReviewDBEntity.builder()
                .id(REVIEW_ID)
                .userId(USER_ID)
                .targetId(TARGET_ID)
                .targetType(TARGET_TYPE)
                .title("Titulo")
                .rating(4)
                .comment("Comentario")
                .createdAt(CREATED)
                .updatedAt(UPDATED)
                .build();


        ReviewDomainEntity domainEntity = new ReviewDomainEntity(
                REVIEW_ID, USER_ID, TARGET_ID, TARGET_TYPE,
                "Titulo", 4, "Comentario", CREATED, UPDATED
        );

        given(reviewDBRepository.findAllByTargetIdsAndTargetType(List.of(TARGET_ID), TARGET_TYPE))
                .willReturn(List.of(dbEntity));

        given(reviewsPersistenceMapper.toDomainEntity(dbEntity))
                .willReturn(domainEntity);

        // ---------- When ----------
        List<ReviewDomainEntity> result =
                adapter.findingAllReviewsByTargetsIdsOutputPort(List.of(TARGET_ID), TARGET_TYPE);

        // ---------- Then ----------
        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(domainEntity);
    }


    // ============================================================
    // ================== TEST: deleteReviewById ==================
    // ============================================================
    @Test
    @DisplayName("deleteReviewById debe llamar deleteById")
    void deleteReviewById_shouldCallRepository() {

        // ---------- When ----------
        adapter.deleteReviewById(REVIEW_ID);

        // ---------- Then ----------
        then(reviewDBRepository).should().deleteById(REVIEW_ID);
    }



    @Test
    @DisplayName("findById debe retornar Optional con dominio mapeado")
    void findById_shouldReturnMappedDomain() {

        // ---------- Given ----------
        ReviewDBEntity dbEntity = new ReviewDBEntity();
        ReviewDomainEntity domainEntity = new ReviewDomainEntity(
                REVIEW_ID, USER_ID, TARGET_ID, TARGET_TYPE, "T", 5, "C", CREATED, UPDATED
        );

        given(reviewDBRepository.findById(REVIEW_ID)).willReturn(Optional.of(dbEntity));
        given(reviewsPersistenceMapper.toDomainEntity(dbEntity)).willReturn(domainEntity);

        // ---------- When ----------
        Optional<ReviewDomainEntity> result = adapter.findById(REVIEW_ID);

        // ---------- Then ----------
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(domainEntity);
    }

    @Test
    @DisplayName("findById debe retornar Optional vacío cuando no existe")
    void findById_shouldReturnEmpty() {

        // ---------- Given ----------
        given(reviewDBRepository.findById(REVIEW_ID)).willReturn(Optional.empty());

        // ---------- When ----------
        Optional<ReviewDomainEntity> result = adapter.findById(REVIEW_ID);

        // ---------- Then ----------
        assertThat(result).isEmpty();
    }



    @Test
    @DisplayName("findAllReviewsByTargetId debe mapear y retornar todas las reviews del target")
    void findAllReviewsByTargetId_shouldReturnMappedList() {

        // ---------- Given ----------
        ReviewDBEntity dbEntity = new ReviewDBEntity();
        ReviewDomainEntity domainEntity = new ReviewDomainEntity(
                REVIEW_ID, USER_ID, TARGET_ID, TARGET_TYPE, "A", 3, "C", CREATED, UPDATED
        );

        given(reviewDBRepository.findAllByTargetId(TARGET_ID))
                .willReturn(List.of(dbEntity));

        given(reviewsPersistenceMapper.toDomainEntity(dbEntity))
                .willReturn(domainEntity);

        // ---------- When ----------
        List<ReviewDomainEntity> result = adapter.findAllReviewsByTargetId(TARGET_ID);

        // ---------- Then ----------
        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(domainEntity);
    }


    @Test
    @DisplayName("save debe mapear → guardar → mapear de vuelta")
    void save_shouldMapSaveMapBack() {

        // ---------- Given ----------
        ReviewDomainEntity domain = new ReviewDomainEntity(
                REVIEW_ID, USER_ID, TARGET_ID, TARGET_TYPE,
                "Titulo", 5, "Comentario", CREATED, UPDATED
        );

        ReviewDBEntity dbEntity = new ReviewDBEntity();
        ReviewDBEntity savedEntity = new ReviewDBEntity();

        ReviewDomainEntity mappedBack = new ReviewDomainEntity(
                REVIEW_ID, USER_ID, TARGET_ID, TARGET_TYPE,
                "Titulo", 5, "Comentario", CREATED, UPDATED
        );

        given(reviewsPersistenceMapper.toDbEntity(domain)).willReturn(dbEntity);
        given(reviewDBRepository.save(dbEntity)).willReturn(savedEntity);
        given(reviewsPersistenceMapper.toDomainEntity(savedEntity)).willReturn(mappedBack);

        // ---------- When ----------
        ReviewDomainEntity result = adapter.save(domain);

        // ---------- Then ----------
        then(reviewDBRepository).should().save(dbEntity);
        assertThat(result).isEqualTo(mappedBack);
    }


    @Test
    @DisplayName("findAllByTargetIdsAndTargetTypeAndCreatedAtRange debe mapear lista")
    void findAllByTargetIdsAndTargetTypeAndCreatedAtRange_shouldReturnMappedList() {

        // ---------- Given ----------
        Instant start = Instant.now().minusSeconds(1000);
        Instant end = Instant.now();

        ReviewDBEntity dbEntity = new ReviewDBEntity();
        ReviewDomainEntity domainEntity = new ReviewDomainEntity(
                REVIEW_ID, USER_ID, TARGET_ID, TARGET_TYPE,
                "X", 4, "Y", CREATED, UPDATED
        );

        given(reviewDBRepository.findAllByTargetIdsAndTargetTypeAndCreatedAtRange(
                List.of(TARGET_ID), TARGET_TYPE, start, end))
                .willReturn(List.of(dbEntity));

        given(reviewsPersistenceMapper.toDomainEntity(dbEntity))
                .willReturn(domainEntity);

        // ---------- When ----------
        List<ReviewDomainEntity> result =
                adapter.findAllByTargetIdsAndTargetTypeAndCreatedAtRange(
                        List.of(TARGET_ID), TARGET_TYPE, start, end);

        // ---------- Then ----------
        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(domainEntity);
    }
}
