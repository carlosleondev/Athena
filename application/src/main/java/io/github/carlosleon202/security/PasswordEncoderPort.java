package io.github.carlosleon202.security;

import org.jetbrains.annotations.NotNull;

public interface PasswordEncoderPort {

	@NotNull String encode(final @NotNull String raw);

	boolean matches(
		final @NotNull String raw,
		final @NotNull String encoded
	);
}
