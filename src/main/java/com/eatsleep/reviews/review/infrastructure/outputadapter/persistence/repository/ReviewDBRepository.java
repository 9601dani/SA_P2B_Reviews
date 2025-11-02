package com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.repository;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import com.eatsleep.reviews.review.infrastructure.outputadapter.persistence.entity.ReviewDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewDBRepository extends JpaRepository<ReviewDBEntity, UUID> {

    @Query("""
        SELECT r
        FROM reviews r
        WHERE r.targetId IN :targetIds
          AND r.targetType = :targetType
    """)
    List<ReviewDBEntity> findAllByTargetIdsAndTargetType(
            @Param("targetIds") List<UUID> targetIds,
            @Param("targetType") ReviewTargetType targetType
    );

    @Query("""
        SELECT r
        FROM reviews r
        WHERE r.targetId IN :targetIds
          AND r.targetType = :targetType
          AND r.createdAt BETWEEN :startDate AND :endDate
    """)
    List<ReviewDBEntity> findAllByTargetIdsAndTargetTypeAndCreatedAtRange(
            @Param("targetIds") List<UUID> targetIds,
            @Param("targetType") ReviewTargetType targetType,
            @Param("startDate") Instant startDate,
            @Param("endDate") Instant endDate
    );

    List<ReviewDBEntity> findAllByTargetId(UUID targetId);
}
