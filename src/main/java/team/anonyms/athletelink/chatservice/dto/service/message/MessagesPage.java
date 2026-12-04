package team.anonyms.athletelink.chatservice.dto.service.message;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record MessagesPage(
        List<MessageView> messages,
        UUID cursor
) {
    public record MessageView(
            UUID id,
            UUID senderId,
            UUID sourceId,
            String message,
            Instant createdAt
    ) {
    }
}