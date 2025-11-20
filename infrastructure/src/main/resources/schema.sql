CREATE TABLE users
(
	id            UUID PRIMARY KEY,
	name          VARCHAR(100) NOT NULL,
	email         VARCHAR(255) NOT NULL UNIQUE,
	password_hash VARCHAR(255) NOT NULL,
	created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
	last_login    TIMESTAMP NULL,
	enabled       BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE notes
(
	id             UUID PRIMARY KEY,
	user_id        UUID         NOT NULL,
	title          VARCHAR(255) NOT NULL,
	category       VARCHAR(100),
	content_cipher BLOB         NOT NULL, -- CONTENT
	content_iv     VARBINARY(16) NOT NULL,-- IV AES-GCM
	created_at     TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at     TIMESTAMP NULL,
	is_deleted     BOOLEAN      NOT NULL DEFAULT FALSE,
	CONSTRAINT fk_notes_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE INDEX idx_notes_user ON notes (user_id);
CREATE INDEX idx_notes_created_at ON notes (created_at);
CREATE INDEX idx_notes_category ON notes (category);
