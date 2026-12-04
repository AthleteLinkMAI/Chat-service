package team.anonyms.athletelink.chatservice.dto.controller.message;

import java.time.Instant;
import java.util.UUID;

public record ActivityRequestMessageControllerDto(
        UUID id,
        UUID senderId,
        UUID activityRequestId,
        String message,
        Instant createdAt
) {
}
