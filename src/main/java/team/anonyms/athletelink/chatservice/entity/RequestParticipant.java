package team.anonyms.athletelink.chatservice.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import team.anonyms.athletelink.chatservice.entity.RequestParticipantId;

@Entity
@Getter
@Setter
@Builder
@IdClass(RequestParticipantId.class)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "request_participants")
public class RequestParticipant {
	@Id
	private UUID userId;

	@Id 
	private UUID activityRequestId;
}
