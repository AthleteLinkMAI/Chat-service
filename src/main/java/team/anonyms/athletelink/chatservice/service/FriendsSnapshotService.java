package team.anonyms.athletelink.chatservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.anonyms.athletelink.chatservice.dto.service.kafka.FriendsChange;
import team.anonyms.athletelink.chatservice.repository.FriendsRepository;

/** Friendships as Profile Service reports them; ONLY_FRIENDS private messages are checked against them. */
@Service
@RequiredArgsConstructor
@Slf4j
public class FriendsSnapshotService {

    private final FriendsRepository friendsRepository;

    @Transactional
    public void recordFriendship(FriendsChange event) {
        friendsRepository.insertIfAbsent(event.userId(), event.friendId());
        log.atDebug().setMessage("Friendship snapshot recorded")
                .addKeyValue("userId", event.userId())
                .addKeyValue("friendId", event.friendId())
                .log();
    }

    @Transactional
    public void removeFriendship(FriendsChange event) {
        friendsRepository.deleteBetween(event.userId(), event.friendId());
        log.atDebug().setMessage("Friendship snapshot removed")
                .addKeyValue("userId", event.userId())
                .addKeyValue("friendId", event.friendId())
                .log();
    }
}
