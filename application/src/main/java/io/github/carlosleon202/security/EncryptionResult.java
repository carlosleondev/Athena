package io.github.carlosleon202.port;

public record EncryptionResult(
	byte[] cipherText,
	byte[] iv
) {
}
