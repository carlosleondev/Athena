package io.github.carlosleon202.configuration;

import io.github.carlosleon202.ports.in.CollectionNoteUseCase;
import io.github.carlosleon202.ports.in.CreateNoteUseCase;
import io.github.carlosleon202.ports.in.CreateUserUseCase;
import io.github.carlosleon202.ports.in.DeleteNoteUseCase;
import io.github.carlosleon202.ports.in.LoginUserUseCase;
import io.github.carlosleon202.ports.in.RefreshLoginUseCase;
import io.github.carlosleon202.ports.in.UpdateNoteUseCase;
import io.github.carlosleon202.ports.out.NoteRepository;
import io.github.carlosleon202.ports.out.UserRepository;
import io.github.carlosleon202.security.JwtPort;
import io.github.carlosleon202.security.PasswordEncoderPort;
import io.github.carlosleon202.usecases.note.CollectionNoteDefault;
import io.github.carlosleon202.usecases.note.CreateNoteDefault;
import io.github.carlosleon202.usecases.note.DeleteNoteDefault;
import io.github.carlosleon202.usecases.note.UpdateNoteDefault;
import io.github.carlosleon202.usecases.user.CreateUserDefault;
import io.github.carlosleon202.usecases.user.LoginUserDefault;
import io.github.carlosleon202.usecases.user.RefreshLoginDefault;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

	// User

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

	// Note

	@Bean
	public CreateNoteUseCase createNoteUseCase(final NoteRepository repository) {
		return new CreateNoteDefault(repository);
	}

	@Bean
	public UpdateNoteUseCase updateNoteUseCase(final NoteRepository repository) {
		return new UpdateNoteDefault(repository);
	}

	@Bean
	public DeleteNoteUseCase deleteNoteUseCase(final NoteRepository repository) {
		return new DeleteNoteDefault(repository);
	}

	@Bean
	public CollectionNoteUseCase collectionNoteUseCase(final NoteRepository repository) {
		return new CollectionNoteDefault(repository);
	}
}
