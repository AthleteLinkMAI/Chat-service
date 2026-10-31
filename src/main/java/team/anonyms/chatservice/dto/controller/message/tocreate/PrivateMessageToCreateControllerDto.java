package team.anonyms.chatservice.dto.controller.message.tocreate;

import java.util.UUID;

public record PrivateMessageToCreateControllerDto(
        UUID recipientId,
        String message
) {
}
