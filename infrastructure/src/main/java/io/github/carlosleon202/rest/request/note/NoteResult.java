package io.github.carlosleon202.rest.request.note;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record NoteResult(
	@NotNull String title,
	@NotNull String content,
	@Nullable String category
) {
}
