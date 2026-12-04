package team.anonyms.athletelink.chatservice.mapper;

import org.springframework.stereotype.Component;
import team.anonyms.athletelink.chatservice.dto.controller.message.ActivityRequestMessageControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.ChatMessageControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.PrivateMessageControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.PaginatedActivityRequestMessagesControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.PaginatedChatMessagesControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.PaginatedPrivateMessagesControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.report.ReportControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.report.ShortReportControllerDto;
import team.anonyms.athletelink.chatservice.dto.service.message.MessagesPage;
import team.anonyms.athletelink.chatservice.entity.Message;
import team.anonyms.athletelink.chatservice.entity.Report;

import java.util.List;

@Component
public class MessageMapper {

    public PrivateMessageControllerDto toPrivate(Message m) {
        return new PrivateMessageControllerDto(m.getId(), m.getSenderId(), m.getSourceId(), m.getMessage(), m.getCreatedAt());
    }

    public PrivateMessageControllerDto toPrivate(MessagesPage.MessageView m) {
        return new PrivateMessageControllerDto(m.id(), m.senderId(), m.sourceId(), m.message(), m.createdAt());
    }

    public ChatMessageControllerDto toChat(Message m) {
        return new ChatMessageControllerDto(m.getId(), m.getSenderId(), m.getSourceId(), m.getMessage(), m.getCreatedAt());
    }

    public ActivityRequestMessageControllerDto toActivityRequest(Message m) {
        return new ActivityRequestMessageControllerDto(m.getId(), m.getSenderId(), m.getSourceId(), m.getMessage(), m.getCreatedAt());
    }

    public ActivityRequestMessageControllerDto toActivityRequest(MessagesPage.MessageView m) {
        return new ActivityRequestMessageControllerDto(m.id(), m.senderId(), m.sourceId(), m.message(), m.createdAt());
    }

    public ChatMessageControllerDto toChat(MessagesPage.MessageView m) {
        return new ChatMessageControllerDto(m.id(), m.senderId(), m.sourceId(), m.message(), m.createdAt());
    }

    public PaginatedPrivateMessagesControllerDto toPrivatePage(MessagesPage page) {
        return new PaginatedPrivateMessagesControllerDto(
                page.messages().stream().map(this::toPrivate).toList(), page.cursor());
    }

    public PaginatedChatMessagesControllerDto toChatPage(MessagesPage page) {
        return new PaginatedChatMessagesControllerDto(
                page.messages().stream().map(this::toChat).toList(), page.cursor());
    }

    public PaginatedActivityRequestMessagesControllerDto toActivityRequestPage(MessagesPage page) {
        return new PaginatedActivityRequestMessagesControllerDto(
                page.messages().stream().map(this::toActivityRequest).toList(), page.cursor());
    }

    public ReportControllerDto toReport(Report r) {
        return new ReportControllerDto(
                r.getId(), r.getReporterId(), r.getResponderId(), r.getActivityRequestId(),
                r.getMessageId(), r.getViolation(), r.getDescription(), r.getCreatedAt());
    }

    public ShortReportControllerDto toShortReport(Report r) {
        return new ShortReportControllerDto(r.getId(), r.getReporterId(), r.getResponderId(), r.getViolation());
    }

    public List<ShortReportControllerDto> toShortReports(List<Report> reports) {
        return reports.stream().map(this::toShortReport).toList();
    }
}