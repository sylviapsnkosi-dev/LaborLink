package com.laborlink.request;

import java.time.Instant;

public record JobRequestResponse(
    Long id,
    Long listingId,
    String listingTitle,
    Long workerId,
    Long hirerId,
    String hirerName,
    String message,
    JobRequestStatus status,
    Instant createdAt
) {
    public static JobRequestResponse from(JobRequest request) {
        return new JobRequestResponse(request.getId(), request.getListing().getId(),
            request.getListing().getTitle(), request.getListing().getWorker().getId(),
            request.getHirer().getId(), request.getHirer().getFullName(),
            request.getMessage(), request.getStatus(), request.getCreatedAt());
    }
}