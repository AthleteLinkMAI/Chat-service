package team.anonyms.athletelink.chatservice.dto.service.kafka;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record ActivityRequestChange(
	@NotNull
    UUID userId,

	@NotNull
    UUID activityRequestId
) {
}
