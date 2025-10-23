package com.eatsleep.reviews.review.application.ports.input;

import java.util.UUID;

public interface DeleteReviewByIdInputPort {
    void deleteReviewById(UUID id);
}
