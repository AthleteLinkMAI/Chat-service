package team.anonyms.athletelink.chatservice.dto.controller.message.paginated;

import team.anonyms.athletelink.chatservice.dto.controller.message.ChatMessageControllerDto;

import java.util.List;
import java.util.UUID;

public record PaginatedChatMessagesControllerDto(
        List<ChatMessageControllerDto> messages,
        UUID cursor
) {
}
