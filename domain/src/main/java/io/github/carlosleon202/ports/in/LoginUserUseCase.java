package io.github.carlosleon202.ports.in;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LoginUserUseCase {

	@Nullable String login(
		final @NotNull String email,
		final @NotNull String password
	);
}
