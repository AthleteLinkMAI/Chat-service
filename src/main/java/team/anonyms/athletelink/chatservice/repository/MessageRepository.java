package team.anonyms.athletelink.chatservice.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import team.anonyms.athletelink.chatservice.entity.Message;
import team.anonyms.athletelink.chatservice.enums.Source;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, UUID> {

    @Query("""
        SELECT m FROM Message m
        WHERE m.source = :source AND m.sourceId = :sourceId
          AND (m.createdAt < :cursorCreatedAt OR
               (m.createdAt = :cursorCreatedAt AND m.id < :cursorId))
        ORDER BY m.createdAt DESC, m.id DESC
        """)
    List<Message> findPage(
            @Param("source") Source source,
            @Param("sourceId") UUID sourceId,
            @Param("cursorCreatedAt") Instant cursorCreatedAt,
            @Param("cursorId") UUID cursorId,
            Pageable pageable
    );

    @Query("""
        SELECT m FROM Message m
        WHERE m.source = :source
          AND ((m.senderId = :userId AND m.sourceId = :otherUserId)
            OR (m.senderId = :otherUserId AND m.sourceId = :userId))
          AND (m.createdAt < :cursorCreatedAt OR
               (m.createdAt = :cursorCreatedAt AND m.id < :cursorId))
        ORDER BY m.createdAt DESC, m.id DESC
        """)
    List<Message> findConversationPage(
            @Param("source") Source source,
            @Param("userId") UUID userId,
            @Param("otherUserId") UUID otherUserId,
            @Param("cursorCreatedAt") Instant cursorCreatedAt,
            @Param("cursorId") UUID cursorId,
            Pageable pageable
    );
}