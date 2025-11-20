package io.github.carlosleon202.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtDefaultPort implements JwtPort {

	private final long expirationMillis;
	private final SecretKey key;

	public JwtDefaultPort(
		@Value("${app.jwt.secret}") String secretB64,
		@Value("${app.jwt.expiration-ms}") long expirationMillis
	) {
		this.expirationMillis = expirationMillis;
		this.key = Keys.hmacShaKeyFor(io.jsonwebtoken.io.Decoders.BASE64.decode(secretB64));
	}

	@Override
	public @NotNull String generateToken(
		@NotNull UUID identifier,
		@NotNull String email
	) {
		final Date now = new Date();
		final Date exp = new Date(now.getTime() + expirationMillis);

		return Jwts.builder()
			       .subject(identifier.toString())
			       .claim("email", email)
			       .issuedAt(now)
			       .expiration(exp)
			       .signWith(key)
			       .compact();
	}

	@Override
	public boolean validateToken(@NotNull String token) {
		try {
			final Claims claims = extractClaim(token);
			final Instant expiration = claims.getExpiration().toInstant();
			return expiration.isAfter(Instant.now());
		} catch (final Exception e) {
			return false;
		}
	}

	@Override
	public @Nullable UUID extractUserIdentifier(@NotNull String token) {
		try {
			final Claims claims = extractClaim(token);
			return UUID.fromString(claims.getSubject());
		} catch (final Exception e) {
			return null;
		}
	}

	private @NotNull Claims extractClaim(@NotNull String token) {
		return Jwts.parser()
			       .verifyWith(this.key)
			       .build()
			       .parseSignedClaims(token)
			       .getPayload();
	}
}
