package io.github.carlosleon202.ports.out;

import io.github.carlosleon202.model.User;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

	@NotNull User save(
		final @NotNull String username,
		final @NotNull String email,
		final @NotNull String rawPassword
	);

	void put(final @NotNull User user);

	@NotNull Optional<User> findByIdentifier(final @NotNull UUID identifier);

	@NotNull Optional<User> findByEmail(final @NotNull String email);

	@NotNull Collection<User> allUsers();
}
