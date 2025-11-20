package io.github.carlosleon202.security;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class AesCryptLogic implements CryptLogicPort {

	private static final SecureRandom RANDOM = new SecureRandom();
	private static final String TRANSFORMATION = "AES/GCM/NoPadding";

	private final SecretKey key;

	public AesCryptLogic(final @Value("${app.encryption.secret}") String secretB64) {
		final byte[] keyBytes = Base64.getDecoder().decode(secretB64);
		this.key = new SecretKeySpec(keyBytes, "AES");
	}

	@Override
	public @NotNull EncryptionContent encrypt(final byte[] raw) {
		try {
			byte[] iv = new byte[12];
			RANDOM.nextBytes(iv);

			final Cipher cipher = Cipher.getInstance(TRANSFORMATION);
			GCMParameterSpec spec = new GCMParameterSpec(128, iv);
			cipher.init(Cipher.ENCRYPT_MODE, key, spec);

			final byte[] cipherBytes = cipher.doFinal(raw);
			return new EncryptionContent(cipherBytes, iv);
		} catch (final Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public byte[] decrypt(final @NotNull EncryptionContent result) {
		try {
			final Cipher cipher = Cipher.getInstance(TRANSFORMATION);
			final GCMParameterSpec spec = new GCMParameterSpec(128, result.iv());
			cipher.init(Cipher.DECRYPT_MODE, key, spec);
			return cipher.doFinal(result.cipherText());
		} catch (final Exception e) {
			throw new RuntimeException(e);
		}
	}
}
