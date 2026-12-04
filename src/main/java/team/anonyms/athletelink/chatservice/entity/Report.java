package team.anonyms.athletelink.chatservice.entity;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import team.anonyms.athletelink.chatservice.enums.Violation;

@Entity 
@Getter 
@Setter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "report")
public class Report {
	@Id 
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@NotNull 
	private UUID reporterId;

	@NotNull
	private UUID responderId;

	@NotNull
	private UUID activityRequestId;

	@NotNull
	private UUID messageId;

	@NotNull
	@Enumerated(EnumType.STRING)
	@JdbcTypeCode(SqlTypes.NAMED_ENUM)
	private Violation violation;

	@NotNull 
	private String description;

	@CreationTimestamp
	private  Instant createdAt;

	private UUID closedBy;
}
