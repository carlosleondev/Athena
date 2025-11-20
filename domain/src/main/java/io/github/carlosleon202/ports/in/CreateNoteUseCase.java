package io.github.carlosleon202.ports.in;

import io.github.carlosleon202.model.Note;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface CreateNoteUseCase {

	@NotNull Note create(
		final @NotNull UUID userIdentifier,
		final @NotNull String title,
		final @NotNull String content,
		final @Nullable String category
	);
}
