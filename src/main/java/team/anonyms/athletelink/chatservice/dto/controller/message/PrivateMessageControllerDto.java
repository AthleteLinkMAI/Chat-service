package team.anonyms.athletelink.chatservice.dto.controller.message;

import java.time.Instant;
import java.util.UUID;

public record PrivateMessageControllerDto(
        UUID id,
        UUID senderId,
        UUID recipientId,
        String message,
        Instant createdAt
) {
}
