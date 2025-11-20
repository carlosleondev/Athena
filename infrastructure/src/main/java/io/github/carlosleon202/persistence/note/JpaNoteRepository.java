package io.github.carlosleon202.persistence.note;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.UUID;

@Repository
public interface JpaNoteRepository
	extends JpaRepository<NoteEntity, UUID> {

	@NotNull Collection<NoteEntity> findByUserId(final @NotNull UUID userId);
}
