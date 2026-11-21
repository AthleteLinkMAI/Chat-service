package team.anonyms.athletelink.chatservice.dto.service.kafka;

import team.anonyms.athletelink.chatservice.enums.MessagePolicy;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record ProfileChange(
	@NotNull
    UUID userId,

	@NotNull
    MessagePolicy messagePolicy
) {
}
