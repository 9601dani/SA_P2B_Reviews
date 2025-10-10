package com.eatsleep.reviews.review.infrastructure.persistence.repository;

import com.eatsleep.reviews.review.infrastructure.persistence.entity.ReviewDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewDBRepository extends JpaRepository<ReviewDBEntity, UUID> {



}
