package io.github.carlosleon202.ports.in;

import io.github.carlosleon202.model.Note;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface UpdateNoteUseCase {

	@NotNull Note update(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier,
		final @NotNull String newTitle,
		final @NotNull String newContent,
		final @Nullable String newCategory
	);
}
