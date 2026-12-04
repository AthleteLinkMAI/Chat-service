package team.anonyms.athletelink.chatservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.anonyms.athletelink.chatservice.dto.service.message.MessagesPage;
import team.anonyms.athletelink.chatservice.entity.Message;
import team.anonyms.athletelink.chatservice.entity.Profile;
import team.anonyms.athletelink.chatservice.enums.MessagePolicy;
import team.anonyms.athletelink.chatservice.enums.Source;
import team.anonyms.athletelink.chatservice.enums.UserRole;
import team.anonyms.athletelink.chatservice.exception.ForbiddenException;
import team.anonyms.athletelink.chatservice.repository.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

@Service
@RequiredArgsConstructor
public class MessageService {
    private static final Instant FIRST_PAGE_TIME = Instant.parse("9999-12-31T23:59:59Z");
    private static final UUID FIRST_PAGE_ID = new UUID(-1L, -1L);

    private final MessageRepository messageRepository;
    private final FriendsRepository friendsRepository;
    private final ProfileRepository profileRepository;
    private final RequestParticipantRepository requestParticipantRepository;
    private final ChatUserRepository chatUserRepository;

    @Transactional(readOnly = true)
    public MessagesPage getPrivate(UUID userId, UUID otherUserId, UUID cursor, int size) {
        validatePageSize(size);
        Message after = cursorWithin(cursor, message -> message.getSource() == Source.USER
                && (isFromTo(message, userId, otherUserId) || isFromTo(message, otherUserId, userId)));
        return toPage(messageRepository.findConversationPage(Source.USER, userId, otherUserId,
                after == null ? FIRST_PAGE_TIME : after.getCreatedAt(), after == null ? FIRST_PAGE_ID : after.getId(),
                PageRequest.of(0, size + 1)), size);
    }

    @Transactional
    public Message createPrivate(UUID senderId, UUID recipientId, String text) {
        validateText(text);
        if (senderId.equals(recipientId)) throw new ForbiddenException("Cannot message yourself");
        MessagePolicy policy = profileRepository.findById(recipientId)
                .map(Profile::getMessagePolicy)
                .orElse(MessagePolicy.EVERYBODY);
        switch (policy) {
            case NO_ONE -> throw new ForbiddenException("Recipient does not accept private messages");
            case ONLY_FRIENDS -> {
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

    /** A request's chat is readable by its participants and by admins and moderators. */
    @Transactional(readOnly = true)
    public MessagesPage getActivityRequest(
            UUID userId, UserRole userRole, UUID activityRequestId, UUID cursor, int size) {
        if (userRole != UserRole.ADMIN && userRole != UserRole.MODERATOR) {
            requireParticipant(userId, activityRequestId);
        }
        return loadPage(Source.ACTIVITY_REQUEST, activityRequestId, cursor, size);
    }

    @Transactional
    public Message createActivityRequest(UUID userId, UserRole userRole, UUID activityRequestId, String text) {
        validateText(text);

        // an admin may write to any request chat, e.g. while handling a disputed result
        if (userRole != UserRole.ADMIN) {
            requireParticipant(userId, activityRequestId);
        }

        return messageRepository.save(Message.builder()
                .senderId(userId).source(Source.ACTIVITY_REQUEST).sourceId(activityRequestId).message(text).build());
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
        validatePageSize(size);
        Message after = cursorWithin(cursor,
                message -> message.getSource() == source && message.getSourceId().equals(sourceId));
        return toPage(messageRepository.findPage(source, sourceId,
                after == null ? FIRST_PAGE_TIME : after.getCreatedAt(), after == null ? FIRST_PAGE_ID : after.getId(),
                PageRequest.of(0, size + 1)), size);
    }

    private static boolean isFromTo(Message message, UUID senderId, UUID recipientId) {
        return message.getSenderId().equals(senderId) && message.getSourceId().equals(recipientId);
    }

    private void validatePageSize(int size) {
        if (size < 1 || size > 100) throw new IllegalArgumentException("size must be between 1 and 100");
    }

    private Message cursorWithin(UUID cursor, Predicate<Message> belongs) {
        if (cursor == null) return null;
        Message message = messageRepository.findById(cursor)
                .orElseThrow(() -> new IllegalArgumentException("Invalid cursor"));
        if (!belongs.test(message)) {
            throw new ForbiddenException("The cursor belongs to another conversation");
        }
        return message;
    }

    private MessagesPage toPage(List<Message> rows, int size) {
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