package com.laborlink.request;

import jakarta.validation.constraints.NotNull;

public record UpdateJobRequestStatus(@NotNull JobRequestStatus status) {}