package io.github.carlosleon202.usecases.note;

import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.ports.in.CollectionNoteUseCase;
import io.github.carlosleon202.ports.out.NoteRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.UUID;

public class CollectionNoteDefault
	implements CollectionNoteUseCase {

	private final NoteRepository repository;

	public CollectionNoteDefault(final @NotNull NoteRepository repository) {
		this.repository = repository;
	}

	@Override
	public @NotNull Collection<Note> list(final @NotNull UUID userIdentifier) {
		return this.repository.findByUserIdentifier(userIdentifier);
	}
}
