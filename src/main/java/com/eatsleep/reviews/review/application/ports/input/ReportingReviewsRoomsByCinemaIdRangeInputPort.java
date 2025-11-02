package com.eatsleep.reviews.review.application.ports.input;

import com.eatsleep.reviews.review.application.usecase.reporting.ReportingRangeDto;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;

import java.util.List;

public interface ReportingReviewsRoomsByCinemaIdRangeInputPort {
    List<TargetTypeReviewsDomainEntity> reportingReviewsRoomsByCinemaIdRange(ReportingRangeDto dto);
}
