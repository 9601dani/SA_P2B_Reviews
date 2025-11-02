package com.eatsleep.reviews.review.infrastructure.outputadapter.persistence;

import com.eatsleep.reviews.common.infrastructure.annotation.PersistenceAdapter;
import com.eatsleep.reviews.review.application.ports.output.*;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.entity.ReviewDBEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.mapper.ReviewsPersistenceMapper;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.repository.ReviewDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class ReviewsRepositoryOutputAdapter implements FindingAllReviewsByTargetsIdsOutputPort, DeleteReviewByIdOutputPort,
        FindingReviewByIdOutputPort, FindingAllReviewsByTargetIdOutputPort, StoringReviewOutputPort, FindingAllReviewsByTargetsIdsRangeOutputPort {

    private final ReviewDBRepository reviewDBRepository;
    private final ReviewsPersistenceMapper reviewsPersistenceMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDomainEntity> findingAllReviewsByTargetsIdsOutputPort(List<UUID> targetIds, ReviewTargetType targetType) {
        return reviewDBRepository.findAllByTargetIdsAndTargetType(targetIds, targetType)
                .stream()
                .map(reviewsPersistenceMapper::toDomainEntity)
                .toList();
    }

    @Override
    public void deleteReviewById(UUID id) {
        reviewDBRepository.deleteById(id);
    }

    @Override
    public Optional<ReviewDomainEntity> findById(UUID id) {
        return reviewDBRepository.findById(id)
                .map(reviewsPersistenceMapper::toDomainEntity);
    }

    @Override
    public List<ReviewDomainEntity> findAllReviewsByTargetId(UUID targetId) {
        return reviewDBRepository.findAllByTargetId(targetId)
                .stream()
                .map(reviewsPersistenceMapper::toDomainEntity)
                .toList();
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public ReviewDomainEntity save(ReviewDomainEntity reviewDomainEntity) {
        ReviewDBEntity reviewDB = reviewsPersistenceMapper.toDbEntity(reviewDomainEntity);

        ReviewDBEntity savedReviewDB = reviewDBRepository.save(reviewDB);

        return reviewsPersistenceMapper.toDomainEntity(savedReviewDB);

    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDomainEntity> findAllByTargetIdsAndTargetTypeAndCreatedAtRange(List<UUID> targetIds, ReviewTargetType targetType, Instant startDate, Instant endDate) {
        return reviewDBRepository
                .findAllByTargetIdsAndTargetTypeAndCreatedAtRange(targetIds, targetType, startDate, endDate)
                .stream()
                .map(reviewsPersistenceMapper::toDomainEntity)
                .toList();
    }
}
