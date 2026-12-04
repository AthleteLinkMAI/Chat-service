package team.anonyms.athletelink.chatservice.dto.controller.report;

import team.anonyms.athletelink.chatservice.enums.Violation;

import java.time.Instant;
import java.util.UUID;

public record ReportControllerDto(
        UUID id,
        UUID reporterId,
        UUID responderId,
        UUID activityRequestId,
        UUID messageId,
        Violation violation,
        String description,
        Instant createdAt
) {
}
