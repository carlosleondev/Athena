package io.github.carlosleon202.rest;

import io.github.carlosleon202.model.Note;
import io.github.carlosleon202.model.User;
import io.github.carlosleon202.rest.request.note.NoteRequest;
import io.github.carlosleon202.services.NoteService;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/note")
public class NoteController {

	private static final Logger logger = LoggerFactory.getLogger(NoteController.class);

	private final NoteService service;

	public NoteController(final NoteService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<Note> create(
		@AuthenticationPrincipal @NotNull User user,
		@RequestBody @NotNull NoteRequest request
	) {
		logger.info("Request to create note for user: {}", user.getIdentifier());

		final Note created = this.service.create(
			user.getIdentifier(),
			request.title(),
			request.content(),
			request.category()
		);

		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@GetMapping
	public ResponseEntity<Collection<Note>> list(@AuthenticationPrincipal @NotNull User user) {
		logger.info("Request to list notes for user: {}", user.getIdentifier());
		final Collection<Note> notes = this.service.list(user.getIdentifier());
		return ResponseEntity.ok(notes);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Note> update(
		@AuthenticationPrincipal @NotNull User user,
		@PathVariable("id") UUID noteId,
		@RequestBody @NotNull NoteRequest request
	) {
		logger.info("Request to update note: {}", noteId);

		final Note updated = this.service.update(
			noteId,
			user.getIdentifier(),
			request.title(),
			request.content(),
			request.category()
		);

		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(
		@AuthenticationPrincipal @NotNull User user,
		@PathVariable("id") UUID noteId
	) {
		logger.info("Request to delete note: {}", noteId);
		this.service.delete(noteId, user.getIdentifier());
		return ResponseEntity.noContent().build();
	}
}