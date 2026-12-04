package team.anonyms.athletelink.chatservice.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import team.anonyms.athletelink.chatservice.entity.Report;

import java.util.List;
import java.util.UUID;

public interface ReportRepository extends JpaRepository<Report, UUID> {

    List<Report> findAllByResponderId(UUID responderId, Pageable pageable);

    @Modifying
    @Query("""
        UPDATE Report r SET r.closedBy = :closedBy
        WHERE r.responderId = :responderId AND r.closedBy IS NULL
        """)
    int closeAllByResponderId(@Param("responderId") UUID responderId,
                              @Param("closedBy") UUID closedBy);
}