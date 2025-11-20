package io.github.carlosleon202.model.request;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public record NoteRequest(
	@NotNull UUID userIdentifier,
	@NotNull String title,
	@NotNull String content,
	@Nullable String category
) {
}
