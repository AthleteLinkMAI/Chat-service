package team.anonyms.athletelink.chatservice.dto.service.kafka;

import java.util.UUID;

public record ActivityRequestChange(
        UUID userId,
        UUID activityRequestId
) {
}
