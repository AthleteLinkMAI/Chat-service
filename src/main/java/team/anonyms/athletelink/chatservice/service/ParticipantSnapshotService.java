package team.anonyms.athletelink.chatservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.anonyms.athletelink.chatservice.dto.service.kafka.ActivityRequestChange;
import team.anonyms.athletelink.chatservice.repository.RequestParticipantRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class ParticipantSnapshotService {

    private final RequestParticipantRepository requestParticipantRepository;

    @Transactional
    public void recordParticipant(ActivityRequestChange event) {
        requestParticipantRepository.insertIfAbsent(event.userId(), event.activityRequestId());
        log.atDebug().setMessage("Request participant snapshot recorded")
                .addKeyValue("userId", event.userId())
                .addKeyValue("activityRequestId", event.activityRequestId())
                .log();
    }
}