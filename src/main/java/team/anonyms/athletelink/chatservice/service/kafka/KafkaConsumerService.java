package team.anonyms.athletelink.chatservice.service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import team.anonyms.athletelink.chatservice.dto.service.kafka.FriendsChange;
import team.anonyms.athletelink.chatservice.dto.service.kafka.ProfileChange;
import team.anonyms.athletelink.chatservice.dto.service.kafka.RequestParticipantChange;
import team.anonyms.athletelink.chatservice.service.FriendsSnapshotService;
import team.anonyms.athletelink.chatservice.service.ParticipantSnapshotService;
import team.anonyms.athletelink.chatservice.service.ProfileSnapshotService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

    private final ObjectMapper objectMapper;
    private final ParticipantSnapshotService participantSnapshotService;
    private final ProfileSnapshotService profileSnapshotService;
    private final FriendsSnapshotService friendsSnapshotService;

    @KafkaListener(
            topics = "${app.kafka.topics.request-participant-changes}",
            groupId = "${spring.application.name}"
    )
    public void receiveRequestParticipantChange(String json) {
        String eventType = readType(json);
        switch (eventType) {
            case RequestParticipantChange.JOINED ->
                    participantSnapshotService.recordParticipant(parse(json, RequestParticipantChange.class));
            case RequestParticipantChange.LEFT ->
                    participantSnapshotService.removeParticipant(parse(json, RequestParticipantChange.class));
            default -> log.atDebug().setMessage("Ignoring unrelated request-participant event")
                    .addKeyValue("eventType", eventType).log();
        }
    }

    @KafkaListener(
            topics = "${app.kafka.topics.profile-changes}",
            groupId = "${spring.application.name}"
    )
    public void receiveProfileChange(String json) {
        String eventType = readType(json);
        if (!ProfileChange.PROFILE_CHANGED.equals(eventType)) {
            log.atDebug().setMessage("Ignoring unrelated profile event")
                    .addKeyValue("eventType", eventType).log();
            return;
        }
        ProfileChange event = parse(json, ProfileChange.class);
        profileSnapshotService.recordProfile(event);
    }

    @KafkaListener(
            topics = "${app.kafka.topics.friends-changes}",
            groupId = "${spring.application.name}"
    )
    public void receiveFriendsChange(String json) {
        String eventType = readType(json);
        switch (eventType) {
            case FriendsChange.CREATE -> friendsSnapshotService.recordFriendship(parse(json, FriendsChange.class));
            case FriendsChange.DELETE -> friendsSnapshotService.removeFriendship(parse(json, FriendsChange.class));
            default -> log.atDebug().setMessage("Ignoring unrelated friends event")
                    .addKeyValue("eventType", eventType).log();
        }
    }

    private String readType(String json) {
        try {
            String type = objectMapper.readTree(json).path("type").asString(null);
            if (type == null) {
                throw new IllegalArgumentException("Kafka event type is required");
            }
            return type;
        } catch (JacksonException exception) {
            throw new IllegalArgumentException("Invalid Kafka event payload", exception);
        }
    }

    private <T> T parse(String json, Class<T> type) {
        try {
            return objectMapper.readValue(json, type);
        } catch (JacksonException exception) {
            throw new IllegalArgumentException("Invalid Kafka event payload", exception);
        }
    }
}
