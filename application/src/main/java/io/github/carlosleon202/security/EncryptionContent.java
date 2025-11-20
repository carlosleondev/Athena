package io.github.carlosleon202.security;

public record EncryptionContent(
	byte[] cipherText,
	byte[] iv
) {
}
