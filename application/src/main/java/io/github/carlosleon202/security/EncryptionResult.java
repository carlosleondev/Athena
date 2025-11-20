package io.github.carlosleon202.security;

public record EncryptionResult(
	byte[] cipherText,
	byte[] iv
) {
}
