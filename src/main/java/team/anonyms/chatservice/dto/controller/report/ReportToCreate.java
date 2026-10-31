package team.anonyms.chatservice.dto.controller.report;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import team.anonyms.chatservice.enums.Violation;

import java.util.UUID;

public record ReportToCreate(
        @NotNull
        UUID responderId,

        @Nullable
        UUID activityRequestId,

        @Nullable
        UUID messageId,

        @NotNull
        Violation violation,

        @Nullable
        String description
) {
}
