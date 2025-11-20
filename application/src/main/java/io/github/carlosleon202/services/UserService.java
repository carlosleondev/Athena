package io.github.carlosleon202.services;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.ports.in.CreateUserUseCase;
import io.github.carlosleon202.ports.in.LoginUserUseCase;
import io.github.carlosleon202.ports.in.RefreshLoginUseCase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class UserService
	implements CreateUserUseCase, LoginUserUseCase, RefreshLoginUseCase {

	private final CreateUserUseCase createUserUseCase;
	private final LoginUserUseCase loginUserUseCase;
	private final RefreshLoginUseCase refreshLoginUseCase;

	public UserService(
		final @NotNull CreateUserUseCase createUserUseCase,
		final @NotNull LoginUserUseCase loginUserUseCase,
		final @NotNull RefreshLoginUseCase refreshLoginUseCase
	) {
		this.createUserUseCase = createUserUseCase;
		this.loginUserUseCase = loginUserUseCase;
		this.refreshLoginUseCase = refreshLoginUseCase;
	}

	@Override
	public @NotNull User create(
		final @NotNull String username,
		final @NotNull String email,
		final @NotNull String password
	) {
		return this.createUserUseCase.create(username, email, password);
	}

	@Override
	public @Nullable String login(final @NotNull String email, final @NotNull String password) {
		return this.loginUserUseCase.login(email, password);
	}

	@Override
	public @NotNull String refresh(final @NotNull User user) {
		return this.refreshLoginUseCase.refresh(user);
	}
}
