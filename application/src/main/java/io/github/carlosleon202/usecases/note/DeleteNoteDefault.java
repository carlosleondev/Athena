package io.github.carlosleon202.usecases.note;

import io.github.carlosleon202.exception.NoPermissionException;
import io.github.carlosleon202.exception.NoteNotFoundException;
import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.ports.in.DeleteNoteUseCase;
import io.github.carlosleon202.ports.out.NoteRepository;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class DeleteNoteDefault
	implements DeleteNoteUseCase {

	private final NoteRepository repository;

	public DeleteNoteDefault(final @NotNull NoteRepository repository) {
		this.repository = repository;
	}

	@Override
	public void delete(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier
	) {
		final Note note = this.repository.findByIdentifier(identifier)
			                  .orElseThrow(() -> new NoteNotFoundException(
				                  "NoteIdentifier = " + identifier + " not found."));
		if (!note.getUserIdentifier().equals(userIdentifier)) {
			throw new NoPermissionException("Permission to delete the note is not available.");
		}

		this.repository.delete(identifier);
	}
}
