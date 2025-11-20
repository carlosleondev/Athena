package io.github.carlosleon202.rest.request.user;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record AuthResponse(
	@NotNull String token,
	@NotNull UUID identifier
) {
}
