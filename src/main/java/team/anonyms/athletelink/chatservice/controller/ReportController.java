package team.anonyms.athletelink.chatservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import team.anonyms.athletelink.chatservice.dto.controller.report.*;
import team.anonyms.athletelink.chatservice.enums.UserRole;
import team.anonyms.athletelink.chatservice.mapper.MessageMapper;
import team.anonyms.athletelink.chatservice.service.ReportService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;
    private final MessageMapper mapper;

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/all")
    public List<ShortReportControllerDto> getAllPaginatedShortReports(
            @RequestHeader("X-User-Role") UserRole userRole,
            @RequestParam int page,
            @RequestParam int size
    ) {
        return mapper.toShortReports(reportService.getAll(userRole, page, size));
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public ReportControllerDto getReportById(
            @RequestHeader("X-User-Role") UserRole userRole,
            @RequestParam UUID reportId
    ) {
        return mapper.toReport(reportService.getById(userRole, reportId));
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{userId}")
    public List<ShortReportControllerDto> getAllPaginatedShortReportsByUserId(
            @RequestHeader("X-User-Role") UserRole userRole,
            @PathVariable UUID userId,
            @RequestParam int page,
            @RequestParam int size
    ) {
        return mapper.toShortReports(reportService.getAllByUserId(userRole, userId, page, size));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ReportControllerDto report(
            @RequestHeader("X-User-Id") UUID reportedId,
            @RequestBody @Valid ReportToCreate reportToCreate
    ) {
        return mapper.toReport(reportService.create(reportedId, reportToCreate));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{responderId}")
    public void closeAllReportsByResponderId(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestHeader("X-User-Role") UserRole userRole,
            @PathVariable UUID responderId
    ) {
        reportService.closeAllByResponder(userId, userRole, responderId);
    }
}