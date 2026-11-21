package team.anonyms.athletelink.chatservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.anonyms.athletelink.chatservice.dto.controller.report.ReportToCreate;
import team.anonyms.athletelink.chatservice.entity.Report;
import team.anonyms.athletelink.chatservice.enums.UserRole;
import team.anonyms.athletelink.chatservice.exception.ForbiddenException;
import team.anonyms.athletelink.chatservice.exception.NotFoundException;
import team.anonyms.athletelink.chatservice.repository.MessageRepository;
import team.anonyms.athletelink.chatservice.repository.ReportRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;
    private final MessageRepository messageRepository;

    @Transactional(readOnly = true)
    public List<Report> getAll(UserRole role, int page, int size) {
        requireModerator(role);
        return reportRepository.findAll(PageRequest.of(page, size)).getContent();
    }

    @Transactional(readOnly = true)
    public Report getById(UserRole role, UUID reportId) {
        requireModerator(role);
        return reportRepository.findById(reportId)
                .orElseThrow(() -> new NotFoundException("Report not found"));
    }

    @Transactional(readOnly = true)
    public List<Report> getAllByUserId(UserRole role, UUID userId, int page, int size) {
        requireModerator(role);
        return reportRepository.findAllByResponderId(userId, PageRequest.of(page, size));
    }

    @Transactional
    public Report create(UUID reportedId, ReportToCreate dto) {
        if (dto.messageId() == null) {
            throw new IllegalArgumentException("messageId is required");
        }
        var message = messageRepository.findById(dto.messageId())
                .orElseThrow(() -> new NotFoundException("Message not found"));
        if (!message.getSenderId().equals(dto.responderId())) {
            throw new IllegalArgumentException("Reported message does not belong to responder");
        }
        Report report = Report.builder()
                .reporterId(reportedId)
                .responderId(dto.responderId())
                .activityRequestId(dto.activityRequestId())
                .messageId(dto.messageId())
                .violation(dto.violation())
                .description(dto.description() != null ? dto.description() : "")
                .build();
        return reportRepository.save(report);
    }

    @Transactional
    public void closeAllByResponder(UUID userId, UserRole role, UUID responderId) {
        requireModerator(role);
        reportRepository.closeAllByResponderId(responderId, userId);
    }

    private void requireModerator(UserRole role) {
        if (role != UserRole.ADMIN && role != UserRole.MODERATOR) {
            throw new ForbiddenException("Moderator or admin role required");
        }
    }
}