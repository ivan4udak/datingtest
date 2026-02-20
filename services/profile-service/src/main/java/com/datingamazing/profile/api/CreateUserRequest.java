package com.datingamazing.profile.api;

import jakarta.validation.constraints.NotNull;

public record CreateUserRequest(
        @NotNull Long telegramId,
        String username
) {}
