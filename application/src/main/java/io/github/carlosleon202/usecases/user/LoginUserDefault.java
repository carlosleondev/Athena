package io.github.carlosleon202.usecases.user;

import io.github.carlosleon202.exception.UserCredentialException;
import io.github.carlosleon202.model.User;
import io.github.carlosleon202.security.JwtPort;
import io.github.carlosleon202.security.PasswordEncoderPort;
import io.github.carlosleon202.ports.in.LoginUserUseCase;
import io.github.carlosleon202.ports.out.UserRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.Optional;

public class LoginUserDefault implements LoginUserUseCase {

	private static final Logger logger = LoggerFactory.getLogger(LoginUserDefault.class);

	private final UserRepository repository;
	private final PasswordEncoderPort passwordEncoder;
	private final JwtPort jwtPort;

	public LoginUserDefault(
		final @NotNull UserRepository repository,
		final @NotNull PasswordEncoderPort passwordEncoder,
		final @NotNull JwtPort jwtPort
	) {
		this.repository = repository;
		this.passwordEncoder = passwordEncoder;
		this.jwtPort = jwtPort;
	}

	@Override
	public @Nullable String login(
		final @NotNull String email,
		final @NotNull String password
	) {
		logger.debug("Intent login(email={}, password={})", email, password);
		final Optional<User> optional = this.repository.findByEmail(email);

		if (optional.isEmpty()) {
			return null;
		}

		final User user = optional.get();
		if (!this.passwordEncoder.matches(password, user.getHashPassword())) {
			logger.warn("Credentials invalid by email={}", email);
			throw new UserCredentialException("The email or password is incorrect.");
		}

		user.setLastLogin(Instant.now());
		this.repository.put(user); // update last session

		final String token = jwtPort.generateToken(user.getIdentifier(), user.getEmail());
		logger.debug("logged in correctly by email={}", email);
		return token;
	}
}
