package team.anonyms.chatservice.dto.controller.message.tocreate;

import java.util.UUID;

public record ActivityRequestMessageToCreateControllerDto(
        UUID activityRequestId,
        String message
) {
}
