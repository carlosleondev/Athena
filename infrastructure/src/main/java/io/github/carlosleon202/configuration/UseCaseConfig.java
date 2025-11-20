package io.github.carlosleon202;

import io.github.carlosleon202.ports.in.CreateUserUseCase;
import io.github.carlosleon202.ports.out.UserRepository;
import io.github.carlosleon202.security.PasswordEncoderPort;
import io.github.carlosleon202.usecases.CreateUserDefault;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationUseCaseConfig {

	@Bean
	public CreateUserUseCase createUserUseCase(
		final UserRepository repository,
		final PasswordEncoderPort encoder
	) {
		return new CreateUserDefault(repository, encoder);
	}

}
