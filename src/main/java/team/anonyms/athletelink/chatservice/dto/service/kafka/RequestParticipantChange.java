package team.anonyms.athletelink.chatservice.dto.service.kafka;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

/** Request Service's request.participant.changes event: who may write to a request's chat. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record RequestParticipantChange(
	String type,
	UUID eventId,
	UUID activityRequestId,
	UUID userId
) {
	public static final String JOINED = "PARTICIPANT_JOINED";
	public static final String LEFT = "PARTICIPANT_LEFT";
}
