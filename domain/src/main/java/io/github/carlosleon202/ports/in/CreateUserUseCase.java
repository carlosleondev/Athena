package io.github.carlosleon202.ports.in;

import io.github.carlosleon202.exception.UserAlreadyExistsException;
import io.github.carlosleon202.model.User;
import org.jetbrains.annotations.NotNull;

public interface CreateUserUseCase {

	@NotNull User create(
		final @NotNull String username,
		final @NotNull String email,
		final @NotNull String password
	) throws UserAlreadyExistsException;
}
