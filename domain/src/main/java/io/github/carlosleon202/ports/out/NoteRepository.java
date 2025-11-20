package io.github.carlosleon202.ports.out;

import io.github.carlosleon202.model.Note;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface NoteRepository {

	@NotNull Note save(
		final @NotNull UUID userIdentifier,
		final @NotNull String title,
		final @NotNull String raw,
		final @Nullable String category
	);

	void put(final @NotNull Note note);

	void delete(final @NotNull UUID identifier);

	@NotNull Optional<Note> findByIdentifier(final @NotNull UUID identifier);

	@NotNull Collection<Note> findByUserIdentifier(final @NotNull UUID userIdentifier);
}
