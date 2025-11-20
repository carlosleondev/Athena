package io.github.carlosleon202.usecases.user;

import io.github.carlosleon202.exception.UserAlreadyExistsException;
import io.github.carlosleon202.model.User;
import io.github.carlosleon202.security.PasswordEncoderPort;
import io.github.carlosleon202.ports.in.CreateUserUseCase;
import io.github.carlosleon202.ports.out.UserRepository;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class CreateUserDefault implements CreateUserUseCase {

	private static final Logger logger = LoggerFactory.getLogger(CreateUserDefault.class);

	private final UserRepository repository;
	private final PasswordEncoderPort passwordEncoder;

	public CreateUserDefault(
		final @NotNull UserRepository repository,
		final @NotNull PasswordEncoderPort passwordEncoder
	) {
		this.repository = repository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public @NotNull User create(
		final @NotNull String username,
		final @NotNull String email,
		final @NotNull String password
	) throws UserAlreadyExistsException {
		final Optional<User> optional = this.repository.findByEmail(email);

		if (optional.isPresent()) {
			logger.debug("user already exists email, username = {} email={}", username, email);
			throw new UserAlreadyExistsException("The user has already been created with that email address.");
		}

		final String hash = passwordEncoder.encode(password);
		final User user = this.repository.save(username, email, hash);

		logger.info("Created user, id={} email={}", user.getIdentifier(), user.getEmail());
		return user;
	}
}
