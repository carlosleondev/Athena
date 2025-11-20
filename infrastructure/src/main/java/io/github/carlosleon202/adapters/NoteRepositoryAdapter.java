package io.github.carlosleon202.adapters;

import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.persistence.note.JpaNoteRepository;
import io.github.carlosleon202.persistence.note.NoteEntity;
import io.github.carlosleon202.ports.out.NoteRepository;
import io.github.carlosleon202.security.CryptLogicPort;
import io.github.carlosleon202.security.EncryptionContent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Component
public class NoteRepositoryAdapter
	implements NoteRepository {

	private final JpaNoteRepository repository;
	private final NoteMapper mapper;
	private final CryptLogicPort port;

	public NoteRepositoryAdapter(
		final JpaNoteRepository repository,
		final NoteMapper mapper,
		final CryptLogicPort port
	) {
		this.repository = repository;
		this.mapper = mapper;
		this.port = port;
	}

	@Override
	public @NotNull Note save(
		final @NotNull UUID userIdentifier,
		final @NotNull String title,
		final @NotNull String raw,
		final @Nullable String category
	) {
		final EncryptionContent encrypted = port.encrypt(raw.getBytes());
		final NoteEntity entity = new NoteEntity(
			userIdentifier,
			title,
			category,
			encrypted.cipherText(),
			encrypted.iv()
		);
		repository.save(entity);
		return this.mapper.toDomain(entity, raw);
	}

	@Override
	public void put(final @NotNull Note note) {
		final EncryptionContent encrypted = port.encrypt(note.getRaw()
			                                                 .getBytes());
		this.repository.save(this.mapper.toEntity(note, encrypted.cipherText(), encrypted.iv()));
	}

	@Override
	public void delete(final @NotNull UUID identifier) {
		this.repository.deleteById(identifier);
	}

	@Override
	public @NotNull Optional<Note> findByIdentifier(final @NotNull UUID identifier) {
		return this.repository.findById(identifier)
			       .map(this::decrypt);
	}

	@Override
	public @NotNull Collection<Note> findByUserIdentifier(final @NotNull UUID userIdentifier) {
		final Collection<NoteEntity> entities = this.repository.findByUserId(userIdentifier);
		return entities.stream()
			       .map(this::decrypt)
			       .toList();
	}

	private @NotNull Note decrypt(final @NotNull NoteEntity entity) {
		final EncryptionContent result = new EncryptionContent(
			entity.getContentCipher(),
			entity.getContentIv()
		);
		final byte[] rawBytes = this.port.decrypt(result);
		return this.mapper.toDomain(entity, new String(rawBytes, StandardCharsets.UTF_8));
	}
}
