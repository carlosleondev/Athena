package io.github.carlosleon202.adapters;

import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.persistence.note.NoteEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

@Component
public class NoteMapper {

	public @NotNull NoteEntity toEntity(
		final @NotNull Note note,
		final byte[] contentCipher,
		final byte[] contentIv
	) {
		return new NoteEntity(
			note.getIdentifier(),
			note.getUserIdentifier(),
			note.getTitle(),
			note.getCategory(),
			contentCipher,
			contentIv,
			note.getCreatedAt(),
			note.getUpdatedAt()
		);
	}

	public @NotNull Note toDomain(
		final @NotNull NoteEntity entity,
		final @NotNull String raw
	) {
		return new Note(
			entity.getId(),
			entity.getUserId(),
			entity.getTitle(),
			raw,
			entity.getCategory(),
			entity.getCreatedAt(),
			entity.getUpdatedAt()
		);
	}
}
