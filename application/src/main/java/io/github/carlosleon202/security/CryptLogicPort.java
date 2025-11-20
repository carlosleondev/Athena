package io.github.carlosleon202.security;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface CryptLogicPort {

	@Nullable EncryptionResult encrypt(final byte[] raw);

	byte[] decrypt(final @NotNull EncryptionResult result);
}
