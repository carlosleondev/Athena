package io.github.carlosleon202.model;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

public class User {

	private final UUID identifier;

	private String username;

	private String email;

	private String hashPassword;

	private Instant createdAt;

	private Instant lastLogin;

	public User(
		final @NotNull UUID identifier,
		final @NotNull String username,
		final @NotNull String email,
		final @NotNull String hashPassword,
		final @NotNull Instant createdAt,
		final @NotNull Instant lastLogin
	) {
		this.identifier = identifier;
		this.username = username;
		this.email = email;
		this.hashPassword = hashPassword;
		this.createdAt = createdAt;
		this.lastLogin = lastLogin;
	}

	public @NotNull UUID getIdentifier() {
		return identifier;
	}

	public @NotNull String getUsername() {
		return username;
	}

	public @NotNull String getEmail() {
		return email;
	}

	public @NotNull String getHashPassword() {
		return hashPassword;
	}

	public @NotNull Instant getCreatedAt() {
		return createdAt;
	}

	public @NotNull Instant getLastLogin() {
		return lastLogin;
	}

	public final void setUsername(final @NotNull String username) {
		this.username = username;
	}

	public final void setEmail(final @NotNull String email) {
		this.email = email;
	}

	public final void setHashPassword(final @NotNull String hashPassword) {
		this.hashPassword = hashPassword;
	}

	public final void setCreatedAt(final @NotNull Instant createdAt) {
		this.createdAt = createdAt;
	}

	public final void setLastLogin(final @NotNull Instant lastLogin) {
		this.lastLogin = lastLogin;
	}
}