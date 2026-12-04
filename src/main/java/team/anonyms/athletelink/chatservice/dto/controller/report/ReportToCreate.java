package team.anonyms.athletelink.chatservice.dto.controller.report;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import team.anonyms.athletelink.chatservice.enums.Violation;

import java.util.UUID;

public record ReportToCreate(
        @NotNull
        UUID responderId,

        @NotNull
        UUID activityRequestId,

        @Nullable
        UUID messageId,

        @NotNull
        Violation violation,

        // the report table requires a non-blank description of at most 512 characters
        @NotBlank
        @Size(max = 512)
        String description
) {
}
