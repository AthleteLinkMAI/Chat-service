package team.anonyms.athletelink.chatservice.dto.controller.message;

import java.time.Instant;
import java.util.UUID;

public record ChatMessageControllerDto(
        UUID id,
        UUID senderId,
        UUID chatId,
        String message,
        Instant createdAt
) {
}
