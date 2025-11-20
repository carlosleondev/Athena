package io.github.carlosleon202.configuration;

import io.github.carlosleon202.ports.in.CreateUserUseCase;
import io.github.carlosleon202.ports.in.LoginUserUseCase;
import io.github.carlosleon202.ports.in.RefreshLoginUseCase;
import io.github.carlosleon202.ports.out.UserRepository;
import io.github.carlosleon202.security.JwtPort;
import io.github.carlosleon202.security.PasswordEncoderPort;
import io.github.carlosleon202.usecases.CreateUserDefault;
import io.github.carlosleon202.usecases.LoginUserDefault;
import io.github.carlosleon202.usecases.RefreshLoginDefault;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

	@Bean
	public CreateUserUseCase createUserUseCase(
		final UserRepository repository,
		final PasswordEncoderPort encoder
	) {
		return new CreateUserDefault(repository, encoder);
	}

	@Bean
	public LoginUserUseCase createLoginUserUseCase(
		final UserRepository repository,
		final PasswordEncoderPort encoder,
		final JwtPort port
	) {
		return new LoginUserDefault(repository, encoder, port);
	}

	@Bean
	public RefreshLoginUseCase createRefreshLoginUseCase(final JwtPort port) {
		return new RefreshLoginDefault(port);
	}

}
