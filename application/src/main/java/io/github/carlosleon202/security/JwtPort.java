package io.github.carlosleon202.security;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface JwtPort {

	@NotNull String generateToken(
		final @NotNull UUID identifier,
		final @NotNull String email
	);

	boolean validateToken(final @NotNull String token);

	@Nullable UUID extractUserIdentifier(final @NotNull String token);
}
