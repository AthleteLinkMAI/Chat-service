package team.anonyms.athletelink.chatservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.anonyms.athletelink.chatservice.dto.service.message.MessagesPage;
import team.anonyms.athletelink.chatservice.entity.Message;
import team.anonyms.athletelink.chatservice.enums.Source;
import team.anonyms.athletelink.chatservice.exception.ForbiddenException;
import team.anonyms.athletelink.chatservice.exception.NotFoundException;
import team.anonyms.athletelink.chatservice.repository.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final FriendsRepository friendsRepository;
    private final ProfileRepository profileRepository;
    private final RequestParticipantRepository requestParticipantRepository;
    private final ChatUserRepository chatUserRepository;

    @Transactional(readOnly = true)
    public MessagesPage getPrivate(UUID senderId, UUID recipientId, UUID cursor, int size) {
        return loadPage(Source.USER, recipientId, cursor, size);
    }

    @Transactional
    public Message createPrivate(UUID senderId, UUID recipientId, String text) {
        validateText(text);
        if (senderId.equals(recipientId)) throw new ForbiddenException("Cannot message yourself");
        var recipient = profileRepository.findById(recipientId)
                .orElseThrow(() -> new NotFoundException("Recipient profile not found"));
        switch (recipient.getMessagePolicy()) {
            case NO_ONE -> throw new ForbiddenException("Recipient does not accept private messages");
            case ONLY_FRIEND -> {
                if (!friendsRepository.existsBetween(senderId, recipientId))
                    throw new ForbiddenException("Recipient accepts messages from friends only");
            }
            case EVERYBODY -> { }
        }
        return messageRepository.save(Message.builder()
                .senderId(senderId).source(Source.USER).sourceId(recipientId).message(text).build());
    }

    @Transactional(readOnly = true)
    public MessagesPage getChat(UUID userId, UUID chatId, UUID cursor, int size) {
        requireChatMember(userId, chatId);
        return loadPage(Source.CHAT, chatId, cursor, size);
    }

    @Transactional
    public Message createChat(UUID userId, UUID chatId, String text) {
        validateText(text);
        requireChatMember(userId, chatId);
        return messageRepository.save(Message.builder()
                .senderId(userId).source(Source.CHAT).sourceId(chatId).message(text).build());
    }

    @Transactional(readOnly = true)
    public MessagesPage getActivityRequest(UUID userId, UUID activityRequestId, UUID cursor, int size) {
        requireParticipant(userId, activityRequestId);
        return loadPage(Source.USER, activityRequestId, cursor, size);
    }

    @Transactional
    public Message createActivityRequest(UUID userId, UUID activityRequestId, String text) {
        validateText(text);
        requireParticipant(userId, activityRequestId);
        return messageRepository.save(Message.builder()
                .senderId(userId).source(Source.USER).sourceId(activityRequestId).message(text).build());
    }

    private void requireChatMember(UUID userId, UUID chatId) {
        if (!chatUserRepository.existsByUserIdAndChatId(userId, chatId))
            throw new ForbiddenException("User is not a member of the chat");
    }

    private void requireParticipant(UUID userId, UUID activityRequestId) {
        if (!requestParticipantRepository.existsByUserIdAndActivityRequestId(userId, activityRequestId))
            throw new ForbiddenException("User is not a participant of the activity request");
    }

    private void validateText(String text) {
        if (text == null || text.isBlank() || text.length() > 512)
            throw new IllegalArgumentException("message must be non-blank and <= 512 chars");
    }

    private MessagesPage loadPage(Source source, UUID sourceId, UUID cursor, int size) {
        if (size < 1 || size > 100) throw new IllegalArgumentException("size must be between 1 and 100");
        Instant cursorCreatedAt = null;
        UUID cursorId = null;
        if (cursor != null) {
            Message c = messageRepository.findById(cursor)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid cursor"));
            cursorCreatedAt = c.getCreatedAt();
            cursorId = c.getId();
        }
        List<Message> rows = messageRepository.findPage(
                source, sourceId, cursorCreatedAt, cursorId, PageRequest.of(0, size + 1));
        UUID nextCursor = null;
        if (rows.size() > size) {
            rows = rows.subList(0, size);
            nextCursor = rows.get(rows.size() - 1).getId();
        }
        var views = rows.stream().map(m -> new MessagesPage.MessageView(
                m.getId(), m.getSenderId(), m.getSourceId(), m.getMessage(), m.getCreatedAt())).toList();
        return new MessagesPage(views, nextCursor);
    }
}