package team.anonyms.chatservice.dto.controller.message.paginated;

import team.anonyms.chatservice.dto.controller.message.ChatMessageControllerDto;

import java.util.List;
import java.util.UUID;

public record PaginatedChatMessagesControllerDto(
        List<ChatMessageControllerDto> messages,
        UUID cursor
) {
}
