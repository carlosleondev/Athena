package io.github.carlosleon202.usecases.note;

import io.github.carlosleon202.exception.NoPermissionException;
import io.github.carlosleon202.exception.NoteNotFoundException;
import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.ports.in.UpdateNoteUseCase;
import io.github.carlosleon202.ports.out.NoteRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public class UpdateNoteDefault
	implements UpdateNoteUseCase {

	private final NoteRepository repository;

	public UpdateNoteDefault(final @NotNull NoteRepository repository) {
		this.repository = repository;
	}

	@Override
	public @NotNull Note update(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier,
		final @NotNull String newTitle,
		final @NotNull String newContent,
		final @Nullable String newCategory
	) {
		final Note note = this.repository.findByIdentifier(identifier)
			                      .orElseThrow(() -> new NoteNotFoundException(
				                      "Note Identifier = " + identifier));

		if (!note.getUserIdentifier().equals(userIdentifier)) {
			throw new NoPermissionException("No permission to update note.");
		}

		note.setTitle(newTitle);
		note.setRaw(newContent);
		note.setCategory(newCategory);
		note.setUpdatedAt(Instant.now());
		this.repository.put(note);
		return note;
	}
}
