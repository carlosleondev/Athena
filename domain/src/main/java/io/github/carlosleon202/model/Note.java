package io.github.carlosleon202.note;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

public record Note(
	@NotNull UUID identifier,
	@NotNull UUID userIdentifier,
	@NotNull String title,
	@NotNull String raw,
	@NotNull Instant createdAt,
	@NotNull Instant updatedAt
) {
	
}
