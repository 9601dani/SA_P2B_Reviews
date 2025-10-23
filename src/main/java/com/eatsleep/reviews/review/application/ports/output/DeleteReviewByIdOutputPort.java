package com.eatsleep.reviews.review.application.ports.output;

import java.util.UUID;

public interface DeleteReviewByIdOutputPort {
    void deleteReviewById(UUID id);
}
