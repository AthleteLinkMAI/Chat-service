package team.anonyms.athletelink.chatservice.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import team.anonyms.athletelink.chatservice.entity.Friends;
import team.anonyms.athletelink.chatservice.entity.FriendsId;

public interface FriendsRepository extends JpaRepository<Friends, FriendsId> {
	@Query("""
		SELECT f From Friends f
		WHERE f.userId = :userId OR f.friendId = :userId
		""")
	List<Friends> findAllByUserId(@Param("userId") UUID userId);

	@Query("""
		SELECT COUNT(f) > 0 From Friends f
		WHERE (f.userId = :a AND f.friendId = :b)
		OR (f.userId = :b AND f.friendId = :a)
		""")
	boolean existsBetween(@Param("a") UUID a,
						  @Param ("b") UUID b);
	
	@Transactional 
	@Modifying 
	@Query(value = """
		INSERT INTO friends (user_id, friend_id)
		VALUES (LEAST(:a, :b), GREATEST(:a, :b))
		ON CONFLICT (user_id, friend_id) DO NOTHING
		""", nativeQuery = true)
	void insertIfAbsent(@Param("a") UUID a,
						@Param("b") UUID b);

	/** Pairs are stored ordered (user_id < friend_id), so either order of a and b finds them. */
	@Transactional
	@Modifying
	@Query(value = """
		DELETE FROM friends
		WHERE user_id = LEAST(:a, :b) AND friend_id = GREATEST(:a, :b)
		""", nativeQuery = true)
	void deleteBetween(@Param("a") UUID a,
					   @Param("b") UUID b);
	
	@Transactional
	@Modifying
	@Query(value = """
		DELETE FROM Friends f WHERE f.userId = :userId OR f.friendId = :userId
		""", nativeQuery = true)
	void deleteAllByUserId(@Param("userId") UUID userId);
}
