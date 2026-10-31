package team.anonyms.chatservice.dto.controller.message.paginated;

import team.anonyms.chatservice.dto.controller.message.PrivateMessageControllerDto;

import java.util.List;
import java.util.UUID;

public record PaginatedPrivateMessagesControllerDto(
        List<PrivateMessageControllerDto> messages,
        UUID cursor
) {
}
