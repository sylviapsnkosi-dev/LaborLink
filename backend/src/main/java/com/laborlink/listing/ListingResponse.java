package com.laborlink.listing;

import java.math.BigDecimal;
import java.time.Instant;

public record ListingResponse(
    Long id,
    Long workerId,
    String workerName,
    String title,
    String category,
    String description,
    BigDecimal startingPrice,
    String location,
    boolean active,
    Instant createdAt
) {
    public static ListingResponse from(ServiceListing listing) {
        return new ListingResponse(listing.getId(), listing.getWorker().getId(),
            listing.getWorker().getFullName(), listing.getTitle(), listing.getCategory(),
            listing.getDescription(), listing.getStartingPrice(), listing.getLocation(),
            listing.isActive(), listing.getCreatedAt());
    }
}