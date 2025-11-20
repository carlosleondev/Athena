package io.github.carlosleon202.user;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

public record User(
	@NotNull UUID identifier,
	@NotNull String username,
	@NotNull String email,
	@NotNull Instant createdAt,
	@NotNull Instant lastLogin
) {

}
