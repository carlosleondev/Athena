package io.github.carlosleon202.ports.in;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface DeleteNoteUseCase {

	void delete(
		final @NotNull UUID identifier,
		final @NotNull UUID userIdentifier
	);
}
