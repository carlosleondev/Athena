package io.github.carlosleon202.persistence.note;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "notes")
public class NoteEntity {

	@Id
	@GeneratedValue(generator = "UUID")
	@GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
	@Column(columnDefinition = "BINARY(16)")
	private UUID id;

	@Column(name = "user_id", nullable = false, columnDefinition = "BINARY(16)")
	private UUID userId;

	@Column(nullable = false, length = 255)
	private String title;

	@Column(length = 100)
	private String category;

	@Lob
	@Column(name = "content_cipher", nullable = false)
	private byte[] contentCipher;

	@Column(name = "content_iv", nullable = false, length = 16)
	private byte[] contentIv;

	@Column(name = "created_at", nullable = false)
	private Instant createdAt;

	@Column(name = "updated_at")
	private Instant updatedAt;


	protected NoteEntity() { // JPA
	}

	public NoteEntity(
		UUID id,
		UUID userId,
		String title,
		String category,
		byte[] contentCipher,
		byte[] contentIv,
		Instant createdAt,
		Instant updatedAt
	) {
		this.id = id;
		this.userId = userId;
		this.title = title;
		this.category = category;
		this.contentCipher = contentCipher;
		this.contentIv = contentIv;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public NoteEntity(
		UUID userId,
		String title,
		String category,
		byte[] contentCipher,
		byte[] contentIv
	) {
		this.userId = userId;
		this.title = title;
		this.category = category;
		this.contentCipher = contentCipher;
		this.contentIv = contentIv;
		this.createdAt = Instant.now();
		this.updatedAt = Instant.now();
	}

	public UUID getId() {
		return id;
	}

	public UUID getUserId() {
		return userId;
	}

	public String getTitle() {
		return title;
	}

	public String getCategory() {
		return category;
	}

	public byte[] getContentCipher() {
		return contentCipher;
	}

	public byte[] getContentIv() {
		return contentIv;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public Instant getUpdatedAt() {
		return updatedAt;
	}

	public void setId(final UUID id) {
		this.id = id;
	}

	public void setUserId(final UUID userId) {
		this.userId = userId;
	}

	public void setTitle(final String title) {
		this.title = title;
	}

	public void setCategory(final String category) {
		this.category = category;
	}

	public void setContentCipher(final byte[] contentCipher) {
		this.contentCipher = contentCipher;
	}

	public void setContentIv(final byte[] contentIv) {
		this.contentIv = contentIv;
	}

	public void setCreatedAt(final Instant createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(final Instant updatedAt) {
		this.updatedAt = updatedAt;
	}
}
