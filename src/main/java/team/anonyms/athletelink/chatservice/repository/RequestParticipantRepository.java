package team.anonyms.athletelink.chatservice.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import team.anonyms.athletelink.chatservice.entity.RequestParticipant;
import team.anonyms.athletelink.chatservice.entity.RequestParticipantId;

public interface RequestParticipantRepository extends JpaRepository<RequestParticipant, RequestParticipantId> {
	List<RequestParticipant> findAllByActivityRequestId(UUID activityRequestId);

	List<RequestParticipant> findAllByUserId(UUID userId);

	boolean existsByUserIdAndActivityRequestId(UUID userId, UUID activityRequestId);

	@Transactional 
	@Modifying 
	@Query(value = """
		INSERT INTO request_participants (user_id, activity_request_id)
		VALUES (:userId, :activityRequestId)
		ON CONFLICT (user_id, activity_request_id) DO NOTHING
		""", nativeQuery = true)
	void insertIfAbsent(@Param("userId") UUID userId,
						@Param("activityRequestId") UUID activityRequestId
	);

	@Transactional
	@Modifying
	@Query(value = """
		DELETE FROM request_participants
		WHERE user_id = :userId AND activity_request_id = :activityRequestId
		""", nativeQuery = true)
	void deleteIfPresent(@Param("userId") UUID userId,
						 @Param("activityRequestId") UUID activityRequestId
	);

	@Transactional
	@Modifying
	@Query(value = """
		DELETE FROM RequestParticipants rp WHERE rp.userId = :userId
		""", nativeQuery = true)
	void deleteAllByUserId(@Param("userId") UUID userId);

	@Transactional 
	@Modifying 
	@Query(value = """
		DELETE FROM RequestParticipants rp WHERE rp.activityRequestId = :activityRequestId
		""", nativeQuery = true)
	void deleteAllByActivityRequestId(@Param("activityRequestId") UUID activityRequestId);
}
