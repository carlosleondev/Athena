package io.github.carlosleon202.usecases.note;

import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.ports.in.CreateNoteUseCase;
import io.github.carlosleon202.ports.out.NoteRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class CreateNoteDefault
	implements CreateNoteUseCase {

	private static final Logger logger = LoggerFactory.getLogger(CreateNoteDefault.class);

	private final NoteRepository repository;

	public CreateNoteDefault(final @NotNull NoteRepository repository) {
		this.repository = repository;
	}

	@Override
	public @NotNull Note create(
		final @NotNull UUID userIdentifier,
		final @NotNull String title,
		final @NotNull String content,
		final @Nullable String category
	) {
		logger.info("Create note, userId={}, title={}.", userIdentifier, title);
		return this.repository.save(userIdentifier, title, content, category);
	}
}
