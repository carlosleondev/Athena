package io.github.carlosleon202.rest.request.user;

import org.jetbrains.annotations.NotNull;

public record RegisterRequest(
	@NotNull String username,
	@NotNull String email,
	@NotNull String password
) {
}
