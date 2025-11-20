package io.github.carlosleon202.adapters;

import io.github.carlosleon202.model.User;
import io.github.carlosleon202.persistence.user.UserEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

	public @NotNull UserEntity toEntity(User user) {
		return new UserEntity(
			user.getIdentifier(),
			user.getUsername(),
			user.getEmail(),
			user.getHashPassword(),
			user.getCreatedAt(),
			user.getLastLogin(),
			true // If I have time, I'll add that functionality. :)
		);
	}

	public @NotNull User toDomain(UserEntity entity) {
		return new User(
			entity.getId(),
			entity.getName(),
			entity.getEmail(),
			entity.getPasswordHash(),
			entity.getCreatedAt(),
			entity.getLastLogin()
		);
	}
}
