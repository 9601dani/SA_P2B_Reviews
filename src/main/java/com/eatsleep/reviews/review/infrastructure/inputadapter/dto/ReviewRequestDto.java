package com.eatsleep.reviews.review.infrastructure.inputadapter.dto;

import com.eatsleep.reviews.review.application.usecase.createreview.CreateReviewDto;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Getter
@Setter
public class ReviewRequestDto {
    @NotNull
    UUID userId;
    @NotNull
    String userName;
    @NotNull
    UUID targetId;
    @NotNull
    ReviewTargetType targetType;
    @NotNull
    String title;
    @Positive
    int rating;
    @NotBlank
    String comment;

    public CreateReviewDto toDomain() {

        return new CreateReviewDto(
                userId,
                userName,
                targetId,
                targetType,
                title,
                rating,
                comment
        );
    }

    
}
