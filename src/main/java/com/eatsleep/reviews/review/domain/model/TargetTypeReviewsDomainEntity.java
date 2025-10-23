package com.eatsleep.reviews.review.domain.model;

import com.eatsleep.reviews.common.domain.annotation.DomainEntity;
import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@DomainEntity
@Getter
public class TargetTypeReviewsDomainEntity {

    // si se necesita mas datos se agrega aqui
    private final UUID id;
    private final String name; // room.name, movie.title, snack.name
    private final String imageUrl; // room.imageUrl, movie.posterUrl, snack.imageUrl
    private final ReviewTargetType targetType;
    @Setter
    private List<ReviewDomainEntity> reviews; // lista de reviews asociadas

    public TargetTypeReviewsDomainEntity(UUID id, String name, String imageUrl, ReviewTargetType targetType) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.targetType = targetType;
    }
}
