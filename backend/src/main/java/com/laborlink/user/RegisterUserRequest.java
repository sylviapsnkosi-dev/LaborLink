package com.laborlink.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterUserRequest(
    @NotBlank @Size(max = 80) String fullName,
    @NotBlank @Email @Size(max = 160) String email,
    @NotBlank @Size(max = 40) String phoneNumber,
    @NotNull AccountRole role,
    @Size(max = 120) String location
) {}