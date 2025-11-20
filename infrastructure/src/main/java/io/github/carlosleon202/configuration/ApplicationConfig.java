package io.github.carlosleon202.configuration;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.ports.in.CollectionNoteUseCase;
import io.github.carlosleon202.ports.in.CreateNoteUseCase;
import io.github.carlosleon202.ports.in.CreateUserUseCase;
import io.github.carlosleon202.ports.in.DeleteNoteUseCase;
import io.github.carlosleon202.ports.in.LoginUserUseCase;
import io.github.carlosleon202.ports.in.RefreshLoginUseCase;
import io.github.carlosleon202.ports.in.UpdateNoteUseCase;
import io.github.carlosleon202.ports.out.UserRepository;
import io.github.carlosleon202.security.JwtAuthenticationFilter;
import io.github.carlosleon202.security.JwtPort;
import io.github.carlosleon202.services.NoteService;
import io.github.carlosleon202.services.UserService;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;

@Configuration
public class ApplicationConfig {

	private final UserRepository repository;

	public ApplicationConfig(UserRepository repository) {
		this.repository = repository;
	}

	@Bean
	public JwtAuthenticationFilter jwtAuthenticationFilter(
		final JwtPort jwtPort,
		final UserRepository repository
	) {
		return new JwtAuthenticationFilter(jwtPort, repository);
	}

	@Bean
	public UserService userService(
		CreateUserUseCase createUserUseCase,
		LoginUserUseCase loginUserUseCase,
		RefreshLoginUseCase refreshLoginUseCase
	) {
		return new UserService(
			createUserUseCase,
			loginUserUseCase,
			refreshLoginUseCase
		);
	}

	@Bean
	public NoteService noteService(
		CreateNoteUseCase createNoteUseCase,
		UpdateNoteUseCase updateNoteUseCase,
		DeleteNoteUseCase deleteNoteUseCase,
		CollectionNoteUseCase collectionNoteUseCase
	) {
		return new NoteService(
			createNoteUseCase,
			updateNoteUseCase,
			deleteNoteUseCase,
			collectionNoteUseCase
		);
	}

	@Bean
	public UserDetailsService userDetailsService() {

		return email -> {
			User user = repository.findByEmail(email)
				            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

			return new org.springframework.security.core.userdetails.User(
				user.getEmail(),
				user.getHashPassword(),
				Collections.emptyList()
			);
		};
	}


	@Bean
	public AuthenticationProvider authenticationProvider() {
		final DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService());
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}

	@Bean
	public AuthenticationManager authenticationManager(
		@NotNull AuthenticationConfiguration configuration
	) throws Exception {
		return configuration.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
