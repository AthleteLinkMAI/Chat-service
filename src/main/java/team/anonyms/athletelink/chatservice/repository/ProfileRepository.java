package team.anonyms.athletelink.chatservice.repository;

import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import team.anonyms.athletelink.chatservice.entity.Profile;
import team.anonyms.athletelink.chatservice.enums.MessagePolicy;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {

	Optional<Profile> findByUserId(UUID userId);

	@Transactional 
	@Modifying
	@Query(value = """
		INSERT INTO profile (user_id, message_policy)
		VALUES (:userId, :messagePolicy)
		ON CONFLICT (user_id) DO NOTHING
		""", nativeQuery = true)
	void insertIfAbsent(@Param("userId") UUID userId,
						@Param("messagePolicy") MessagePolicy messagePolicy
	);

	@Transactional
	@Modifying
	@Query(value = """
		INSERT INTO profile (user_id, message_policy)
		VALUES (:userId, CAST(:messagePolicy AS message_policy_enum))
		ON CONFLICT (user_id) DO UPDATE SET message_policy = EXCLUDED.message_policy
		""", nativeQuery = true)
	void upsert(@Param("userId") UUID userId,
				@Param("messagePolicy") String messagePolicy
	);

	@Transactional
	@Modifying
	@Query(value = """
		UPDATE Profile p SET p.messagePolicy = :policy WHERE p.userId = :userId
		""")
	int updateMessagePolicy(@Param("userId") UUID userId,
							@Param("policy") MessagePolicy policy
	);
}
