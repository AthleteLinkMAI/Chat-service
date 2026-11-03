package team.anonyms.athletelink.chatservice.dto.service.kafka;

import team.anonyms.athletelink.chatservice.enums.MessagePolicy;

import java.util.UUID;

public record ProfileChange(
        UUID userId,
        MessagePolicy messagePolicy
) {
}
