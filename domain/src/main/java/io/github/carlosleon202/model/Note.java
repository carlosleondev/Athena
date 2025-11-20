package io.github.carlosleon202.model;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public record Note(
	@NotNull UUID identifier,
	@NotNull UUID userIdentifier,
	@NotNull String title,
	@NotNull String raw,
	@Nullable String category,
	@NotNull Instant createdAt,
	@NotNull Instant updatedAt
) {
}
