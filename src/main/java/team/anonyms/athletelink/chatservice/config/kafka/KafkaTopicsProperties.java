package team.anonyms.athletelink.chatservice.config.kafka;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app.kafka.topics")
public record KafkaTopicsProperties (
	String requestParticipantChanges,
	String profileChanges,
	String friendsChanges
) {}
