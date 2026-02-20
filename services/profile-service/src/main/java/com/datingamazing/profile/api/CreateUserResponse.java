package com.datingamazing.profile.api;

import java.util.UUID;

public record CreateUserResponse(
        UUID userId,
        long telegramId,
        String username
) {}