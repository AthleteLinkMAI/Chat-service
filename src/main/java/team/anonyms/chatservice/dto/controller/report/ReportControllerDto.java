package team.anonyms.chatservice.dto.controller.report;

import team.anonyms.chatservice.enums.Violation;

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
