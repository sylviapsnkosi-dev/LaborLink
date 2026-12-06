package com.laborlink.listing;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record CreateListingRequest(
    @NotNull Long workerId,
    @NotBlank @Size(max = 100) String title,
    @NotBlank @Size(max = 60) String category,
    @NotBlank @Size(max = 2000) String description,
    @NotNull @PositiveOrZero BigDecimal startingPrice,
    @NotBlank @Size(max = 120) String location
) {}