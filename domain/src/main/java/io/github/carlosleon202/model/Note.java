package io.github.carlosleon202.model;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public class Note {

	private final UUID identifier;
	private UUID userIdentifier;
	private String title;
	private String raw;
	private String category;
	private Instant createdAt;
	private Instant updatedAt;

	public Note(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier,
		final @NotNull String title,
		final @NotNull String raw,
		final @Nullable String category,
		final @NotNull Instant createdAt,
		final @NotNull Instant updatedAt
	) {
		this.identifier = identifier;
		this.userIdentifier = userIdentifier;
		this.title = title;
		this.raw = raw;
		this.category = category;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public @NotNull UUID getIdentifier() {
		return identifier;
	}

	public @NotNull UUID getUserIdentifier() {
		return userIdentifier;
	}

	public @NotNull String getTitle() {
		return title;
	}

	public @NotNull String getRaw() {
		return raw;
	}

	public @Nullable String getCategory() {
		return category;
	}

	public @NotNull Instant getCreatedAt() {
		return createdAt;
	}

	public @NotNull Instant getUpdatedAt() {
		return updatedAt;
	}

	public void setUserIdentifier(final @NotNull UUID userIdentifier) {
		this.userIdentifier = userIdentifier;
	}

	public void setTitle(final @NotNull String title) {
		this.title = title;
	}

	public void setRaw(final @NotNull String raw) {
		this.raw = raw;
	}

	public void setCategory(final @Nullable String category) {
		this.category = category;
	}

	public void setCreatedAt(final @NotNull Instant createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(final @NotNull Instant updatedAt) {
		this.updatedAt = updatedAt;
	}
}
