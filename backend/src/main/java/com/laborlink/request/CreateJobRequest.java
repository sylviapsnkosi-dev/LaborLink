package com.laborlink.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateJobRequest(
    @NotNull Long listingId,
    @NotNull Long hirerId,
    @NotBlank @Size(max = 1500) String message
) {}