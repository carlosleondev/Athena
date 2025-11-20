package io.github.carlosleon202.security;

import io.github.carlosleon202.ports.out.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private final JwtAuthenticationFilter filter;
	private final AuthenticationProvider provider;

	public SecurityConfig(
		final JwtAuthenticationFilter filter,
		final AuthenticationProvider provider
	) {
		this.filter = filter;
		this.provider = provider;
	}

	@Bean
	public JwtAuthenticationFilter jwtAuthenticationFilter(
		final JwtPort jwtPort,
		final UserRepository repository
	) {
		return new JwtAuthenticationFilter(jwtPort, repository);
	}

	@Bean
	public SecurityFilterChain securityFilterChain(final HttpSecurity http) throws Exception {
		http.csrf(AbstractHttpConfigurer::disable)
			.authorizeHttpRequests(req ->
				                       req.requestMatchers("/auth/**")
					                       .permitAll()
					                       .anyRequest()
					                       .authenticated()
			).sessionManagement(session -> session.sessionCreationPolicy(STATELESS))
			.authenticationProvider(provider)
			.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);;

		return http.build();
	}

}
