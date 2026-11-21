package team.anonyms.athletelink.chatservice.service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import team.anonyms.athletelink.chatservice.dto.service.kafka.ActivityRequestChange;
import team.anonyms.athletelink.chatservice.dto.service.kafka.ProfileChange;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

    private static final String ACTIVITY_REQUEST_STARTED = "ACTIVITY_REQUEST_STARTED";
    private static final String PROFILE_CHANGED = "PROFILE_CHANGED";

    private final ObjectMapper objectMapper;
    private final ParticipantSnapshotService participantSnapshotService;
    private final ProfileSnapshotService profileSnapshotService;

    @KafkaListener(
            topics = "${app.kafka.topics.request-participant-changes}",
            groupId = "${spring.application.name}"
    )
    public void receiveActivityRequestChange(String json) {
        String eventType = readType(json);
        if (!ACTIVITY_REQUEST_STARTED.equals(eventType)) {
            log.atDebug().setMessage("Ignoring unrelated request-participant event")
                    .addKeyValue("eventType", eventType).log();
            return;
        }
        ActivityRequestChange event = parse(json, ActivityRequestChange.class);
        participantSnapshotService.recordParticipant(event);
    }

    @KafkaListener(
            topics = "${app.kafka.topics.profile-changes}",
            groupId = "${spring.application.name}"
    )
    public void receiveProfileChange(String json) {
        String eventType = readType(json);
        if (!PROFILE_CHANGED.equals(eventType)) {
            log.atDebug().setMessage("Ignoring unrelated profile event")
                    .addKeyValue("eventType", eventType).log();
            return;
        }
        ProfileChange event = parse(json, ProfileChange.class);
        profileSnapshotService.recordProfile(event);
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