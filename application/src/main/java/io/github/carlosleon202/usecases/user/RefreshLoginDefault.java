package io.github.carlosleon202.usecases.user;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.ports.in.RefreshLoginUseCase;
import io.github.carlosleon202.security.JwtPort;
import org.jetbrains.annotations.NotNull;

public class RefreshLoginDefault implements RefreshLoginUseCase {

	private final JwtPort jwtPort;

	public RefreshLoginDefault(@NotNull JwtPort jwtPort) {
		this.jwtPort = jwtPort;
	}

	@Override
	public @NotNull String refresh(final @NotNull User user) {
		return jwtPort.generateToken(
			user.getIdentifier(),
			user.getEmail()
		);
	}
}
