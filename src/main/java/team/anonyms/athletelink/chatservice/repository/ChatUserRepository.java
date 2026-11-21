package team.anonyms.athletelink.chatservice.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import team.anonyms.athletelink.chatservice.entity.ChatUser;
import team.anonyms.athletelink.chatservice.entity.ChatUserId;
import team.anonyms.athletelink.chatservice.enums.ChatUserRole;

public interface ChatUserRepository extends JpaRepository<ChatUser, ChatUserId> {
	List<ChatUser> findAllByChatId(UUID chatId);
	
	List<ChatUser> findAllByUserId(UUID userId);

	boolean existsByUserIdAndChatId(UUID userId, UUID chatId);

	boolean existsByChatIdAndRole(UUID chatId, ChatUserRole role);

	@Transactional 
	@Modifying 
	@Query(value = """
		INSERT INTO chat_user (user_id, chat_id, role)
		VALUES (:userId, :chatId, :role)
		ON CONFLICT (user_id, chat_id) DO NOTHING
		""", nativeQuery = true)
	void insertIfAbsent(@Param("userId") UUID userId,
						@Param("chatId") UUID chatId,
						@Param("role") ChatUserRole role
	);

	@Transactional
	@Modifying 
	@Query(value = """
		DELETE FROM ChatUser rp WHERE rp.userId = :userId
		""", nativeQuery = true)
	void deleteAllByUserId(@Param("userId") UUID userId);
}
