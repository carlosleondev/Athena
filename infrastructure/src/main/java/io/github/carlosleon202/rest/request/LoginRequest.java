package io.github.carlosleon202.rest.request;

import org.jetbrains.annotations.NotNull;

public record LoginRequest(
	@NotNull String email,
	@NotNull String password
) {
}
