package io.github.carlosleon202.persistence.user;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaUserRepository
	extends JpaRepository<UserEntity, UUID> {

	@NotNull Optional<UserEntity> findByEmail(final @NotNull String email);
}
