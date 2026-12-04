package team.anonyms.athletelink.chatservice.dto.service.kafka;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

/** Profile Service's friends.changes event: a friendship between two users was created or deleted. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record FriendsChange(
	String type,
	UUID userId,
	UUID friendId
) {
	public static final String CREATE = "CREATE";
	public static final String DELETE = "DELETE";
}
