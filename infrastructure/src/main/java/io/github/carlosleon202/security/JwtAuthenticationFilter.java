package io.github.carlosleon202.security;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.ports.out.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private static final String HEADER_START = "Bearer ";
	private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	private final JwtPort jwtPort;
	private final UserRepository repository;

	public JwtAuthenticationFilter(
		final @NotNull JwtPort jwtPort,
		final @NotNull UserRepository repository
	) {
		this.jwtPort = jwtPort;
		this.repository = repository;
	}

	@Override
	protected void doFilterInternal(
		@NotNull HttpServletRequest request,
		@NotNull HttpServletResponse response,
		@NotNull FilterChain filterChain
	) throws ServletException, IOException {

		if (request.getServletPath().contains("/auth")) {
			filterChain.doFilter(request, response);
			return;
		}

		final String header = request.getHeader(HttpHeaders.AUTHORIZATION);

		if (header == null || !header.startsWith(HEADER_START)) {
			filterChain.doFilter(request, response);
			return;
		}

		final String token = header.substring(HEADER_START.length());

		if (!jwtPort.validateToken(token)) {
			log.debug("Invalid JWT token");
			filterChain.doFilter(request, response);
			return;
		}

		final UUID identifier = jwtPort.extractUserIdentifier(token);

		if (identifier == null || SecurityContextHolder.getContext().getAuthentication() != null) {
			filterChain.doFilter(request, response);
			return;
		}

		final User user = repository.findByIdentifier(identifier)
			                  .orElseThrow(() -> new UsernameNotFoundException(identifier.toString()));

		final UsernamePasswordAuthenticationToken authToken =
			new UsernamePasswordAuthenticationToken(
				user,
				null,
				Collections.emptyList()
			);

		authToken.setDetails(new WebAuthenticationDetails(request));
		SecurityContextHolder.getContext().setAuthentication(authToken);

		filterChain.doFilter(request, response);
	}
}
