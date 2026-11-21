package team.anonyms.athletelink.chatservice.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import team.anonyms.athletelink.chatservice.enums.MessagePolicy;

@Entity
@Getter 
@Setter 
@Builder 
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "profile")
public class Profile {
	@Id
	private UUID userId;

	@NotNull
	@Enumerated(EnumType.STRING)
	private MessagePolicy messagePolicy;
}
