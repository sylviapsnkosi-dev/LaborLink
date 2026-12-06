package com.laborlink.review;

import java.time.Instant;

public record ReviewResponse(Long id, Long workerId, String workerName, Long hirerId,
                             String hirerName, int rating, String comment, Instant createdAt) {
    public static ReviewResponse from(Review review) {
        return new ReviewResponse(review.getId(), review.getWorker().getId(),
            review.getWorker().getFullName(), review.getHirer().getId(),
            review.getHirer().getFullName(), review.getRating(), review.getComment(), review.getCreatedAt());
    }
}