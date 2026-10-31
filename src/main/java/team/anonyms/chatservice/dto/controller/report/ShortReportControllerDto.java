package team.anonyms.chatservice.dto.controller.report;

import team.anonyms.chatservice.enums.Violation;

import java.util.UUID;

public record ShortReportControllerDto(
        UUID id,
        UUID reporterId,
        UUID responderId,
        Violation violation
) {
}
