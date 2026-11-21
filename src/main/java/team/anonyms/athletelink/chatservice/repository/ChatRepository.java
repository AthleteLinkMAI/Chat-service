package team.anonyms.athletelink.chatservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import team.anonyms.athletelink.chatservice.entity.Chat;

public interface ChatRepository extends JpaRepository<Chat, UUID> {
	
}
