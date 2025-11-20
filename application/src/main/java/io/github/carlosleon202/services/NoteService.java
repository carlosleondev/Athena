package io.github.carlosleon202.services;

import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.ports.in.CollectionNoteUseCase;
import io.github.carlosleon202.ports.in.CreateNoteUseCase;
import io.github.carlosleon202.ports.in.DeleteNoteUseCase;
import io.github.carlosleon202.ports.in.UpdateNoteUseCase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;

public class NoteService
	implements CreateNoteUseCase, UpdateNoteUseCase, DeleteNoteUseCase, CollectionNoteUseCase {

	private final CreateNoteUseCase createNoteUseCase;
	private final UpdateNoteUseCase updateNoteUseCase;
	private final DeleteNoteUseCase deleteNoteUseCase;
	private final CollectionNoteUseCase collectionNoteUseCase;

	public NoteService(
		final @NotNull CreateNoteUseCase createNoteUseCase,
		final @NotNull UpdateNoteUseCase updateNoteUseCase,
		final @NotNull DeleteNoteUseCase deleteNoteUseCase,
		final @NotNull CollectionNoteUseCase collectionNoteUseCase
	) {
		this.createNoteUseCase = createNoteUseCase;
		this.updateNoteUseCase = updateNoteUseCase;
		this.deleteNoteUseCase = deleteNoteUseCase;
		this.collectionNoteUseCase = collectionNoteUseCase;
	}

	@Override
	public @NotNull Note create(
		final @NotNull UUID userIdentifier,
		final @NotNull String title,
		final @NotNull String content,
		final @Nullable String category
	) {
		return this.createNoteUseCase.create(userIdentifier, title, content, category);
	}

	@Override
	public @NotNull Note update(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier,
		final @NotNull String newTitle,
		final @NotNull String newContent,
		final @Nullable String newCategory
	) {
		return this.updateNoteUseCase.update(identifier, userIdentifier, newTitle, newContent, newCategory);
	}

	@Override
	public void delete(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier
	) {
		this.deleteNoteUseCase.delete(identifier, userIdentifier);
	}

	@Override
	public @NotNull Collection<Note> list(final @NotNull UUID userIdentifier) {
		return this.collectionNoteUseCase.list(userIdentifier);
	}
}
