package io.github.carlosleon202.security;

import org.jetbrains.annotations.NotNull;

public interface CryptLogicPort {

	@NotNull EncryptionContent encrypt(final byte[] raw);

	byte[] decrypt(final @NotNull EncryptionContent result);
}
