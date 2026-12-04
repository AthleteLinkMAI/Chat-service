package team.anonyms.athletelink.chatservice.dto.service.kafka;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import team.anonyms.athletelink.chatservice.enums.MessagePolicy;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

/** Profile Service's profile.changes event: a user's current message policy. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ProfileChange(
	String type,

	@NotNull
    UUID userId,

	@NotNull
    MessagePolicy messagePolicy
) {
	public static final String PROFILE_CHANGED = "PROFILE_CHANGED";
}
