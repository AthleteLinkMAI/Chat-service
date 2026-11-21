package team.anonyms.athletelink.chatservice.dto.service.message;

import java.util.UUID;

public record MessageToCreate(
        UUID senderId,
        UUID sourceId,
        String message
) {
}