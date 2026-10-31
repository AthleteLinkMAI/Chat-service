package team.anonyms.chatservice.dto.controller.message.tocreate;

import java.util.UUID;

public record ChatMessageToCreateControllerDto(
        UUID chatId,
        String message
) {
}
