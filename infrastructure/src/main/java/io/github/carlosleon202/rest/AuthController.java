package io.github.carlosleon202.rest;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.rest.request.user.AuthResponse;
import io.github.carlosleon202.rest.request.user.LoginRequest;
import io.github.carlosleon202.rest.request.user.LoginResponse;
import io.github.carlosleon202.rest.request.user.RegisterRequest;
import io.github.carlosleon202.services.UserService;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	private final UserService service;

	public AuthController(final @NotNull UserService service) {
		this.service = service;
	}

	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(final @RequestBody RegisterRequest request) {
		logger.info("Register request for email={}", request.email());
		final User created = this.service.create(
			request.username(),
			request.email(),
			request.password()
		);
		final String jwt = this.service.refresh(created);
		return ResponseEntity.status(HttpStatus.CREATED)
			       .body(new AuthResponse(jwt, created.getIdentifier()));
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(final @RequestBody LoginRequest request) {
		logger.info("Login request for email={}", request.email());
		final String jwt = this.service.login(request.email(), request.password());

		if (jwt == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}

		return ResponseEntity.ok(new LoginResponse(jwt));
	}
}
