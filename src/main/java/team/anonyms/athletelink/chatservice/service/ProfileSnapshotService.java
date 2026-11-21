package team.anonyms.athletelink.chatservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.anonyms.athletelink.chatservice.dto.service.kafka.ProfileChange;
import team.anonyms.athletelink.chatservice.enums.MessagePolicy;
import team.anonyms.athletelink.chatservice.repository.ProfileRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileSnapshotService {

    private final ProfileRepository profileRepository;

    @Transactional
    public void recordProfile(ProfileChange event) {
        MessagePolicy policy = event.messagePolicy() != null
                ? event.messagePolicy()
                : MessagePolicy.EVERYBODY;
        profileRepository.insertIfAbsent(event.userId(), policy);
        log.atDebug().setMessage("Profile snapshot recorded")
                .addKeyValue("userId", event.userId())
                .addKeyValue("messagePolicy", policy)
                .log();
    }
}