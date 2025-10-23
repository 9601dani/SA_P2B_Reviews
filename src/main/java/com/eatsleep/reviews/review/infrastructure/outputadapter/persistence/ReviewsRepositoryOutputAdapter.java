package com.eatsleep.reviews.review.infrastructure.outputadapter.persistence;

import com.eatsleep.reviews.common.infrastructure.annotation.PersistenceAdapter;
import com.eatsleep.reviews.review.application.ports.output.DeleteReviewByIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetsIdsOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingReviewByIdOutputPort;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.mapper.ReviewsPersistenceMapper;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.repository.ReviewDBRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class ReviewsRepositoryOutputAdapter implements FindingAllReviewsByTargetsIdsOutputPort, DeleteReviewByIdOutputPort,
        FindingReviewByIdOutputPort, FindingAllReviewsByTargetIdOutputPort {

    private final ReviewDBRepository reviewDBRepository;
    private final ReviewsPersistenceMapper reviewsPersistenceMapper;

    @Override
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
}
