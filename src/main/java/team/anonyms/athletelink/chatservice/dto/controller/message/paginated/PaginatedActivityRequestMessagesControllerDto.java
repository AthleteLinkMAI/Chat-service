package team.anonyms.athletelink.chatservice.dto.controller.message.paginated;

import team.anonyms.athletelink.chatservice.dto.controller.message.ActivityRequestMessageControllerDto;

import java.util.List;
import java.util.UUID;

public record PaginatedActivityRequestMessagesControllerDto(
        List<ActivityRequestMessageControllerDto> messages,
        UUID cursor
) {
}
