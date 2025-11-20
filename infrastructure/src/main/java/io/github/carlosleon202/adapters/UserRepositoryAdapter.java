package io.github.carlosleon202.adapters;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.persistence.user.JpaUserRepository;
import io.github.carlosleon202.persistence.user.UserEntity;
import io.github.carlosleon202.ports.out.UserRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Component
public class UserRepositoryAdapter implements UserRepository {

	private final JpaUserRepository repository;
	private final UserMapper mapper;

	public UserRepositoryAdapter(
		final @NotNull JpaUserRepository repository,
		final @NotNull UserMapper mapper
	) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public @NotNull User save(
		final @NotNull String username,
		final @NotNull String email,
		final @NotNull String rawPassword
	) {
		final UserEntity entity = new UserEntity(username, email, rawPassword);
		this.repository.save(entity);
		return this.mapper.toDomain(entity);
	}

	@Override
	public void put(final @NotNull User user) {
		this.repository.save(this.mapper.toEntity(user));
	}

	@Override
	public @NotNull Optional<User> findByIdentifier(final @NotNull UUID identifier) {
		return this.repository.findById(identifier)
			       .map(mapper::toDomain);
	}

	@Override
	public @NotNull Optional<User> findByEmail(final @NotNull String email) {
		return this.repository.findByEmail(email)
			       .map(mapper::toDomain);
	}

	@Override
	public @NotNull Collection<User> allUsers() {
		return this.repository.findAll()
			       .stream().map(mapper::toDomain)
			       .toList();
	}
}
