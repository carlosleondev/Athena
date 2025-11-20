package io.github.carlosleon202.ports.in;

import io.github.carlosleon202.model.Note;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.UUID;

public interface CollectionNoteUseCase {

	@NotNull Collection<Note> list(final @NotNull UUID userIdentifier);
}
