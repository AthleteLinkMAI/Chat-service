package team.anonyms.athletelink.chatservice.dto.controller.message.tocreate;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ActivityRequestMessageToCreateControllerDto(
        @NotNull
        UUID activityRequestId,
        String message
) {
}
