package com.eatsleep.reviews.review.application.usecase.reporting;

import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;
import java.util.UUID;

@Value
@AllArgsConstructor
public class ReportingRangeDto {
    UUID targetId;
    LocalDate startDate;
    LocalDate endDate;
}
