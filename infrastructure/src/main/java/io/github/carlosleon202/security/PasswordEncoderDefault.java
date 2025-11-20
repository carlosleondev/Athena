package io.github.carlosleon202.security;

import org.jetbrains.annotations.NotNull;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoderDefault implements PasswordEncoderPort {

	private final BCryptPasswordEncoder encoder;

	public PasswordEncoderDefault(final BCryptPasswordEncoder encoder) { this.encoder = encoder; }

	@Override
	public @NotNull String encode(final @NotNull String raw) {
		return this.encoder.encode(raw);
	}

	@Override
	public boolean matches(
		final @NotNull String raw,
		final @NotNull String encoded
	) {
		return this.encoder.matches(raw, encoded);
	}
}
