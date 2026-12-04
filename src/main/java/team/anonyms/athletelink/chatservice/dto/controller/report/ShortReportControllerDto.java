package team.anonyms.athletelink.chatservice.dto.controller.report;

import team.anonyms.athletelink.chatservice.enums.Violation;

import java.util.UUID;

public record ShortReportControllerDto(
        UUID id,
        UUID reporterId,
        UUID responderId,
        Violation violation
) {
}
