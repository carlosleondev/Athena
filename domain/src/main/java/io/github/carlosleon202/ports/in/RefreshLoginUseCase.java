package io.github.carlosleon202.ports.in;

import io.github.carlosleon202.model.User;
import org.jetbrains.annotations.NotNull;

public interface RefreshLoginUseCase {

	@NotNull String refresh(final @NotNull User user);
}
