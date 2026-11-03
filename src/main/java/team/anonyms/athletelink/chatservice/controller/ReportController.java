package team.anonyms.athletelink.chatservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import team.anonyms.athletelink.chatservice.enums.UserRole;
import team.anonyms.athletelink.chatservice.dto.controller.report.ReportControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.report.ReportToCreate;
import team.anonyms.athletelink.chatservice.dto.controller.report.ShortReportControllerDto;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/report")
public class ReportController {
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/all")
    public List<ShortReportControllerDto> getAllPaginatedShortReports(
            @RequestHeader("X-User-Role") UserRole userRole,
            @RequestParam int page,
            @RequestParam int size
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public ReportControllerDto getReportById(
            @RequestHeader("X-User-Role") UserRole userRole,
            @RequestParam UUID reportId
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{userId}")
    public List<ShortReportControllerDto> getAllPaginatedShortReportsByUserId(
            @RequestHeader("X-User-Role") UserRole userRole,
            @PathVariable UUID userId,
            @RequestParam int page,
            @RequestParam int size
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ReportControllerDto report(
            @RequestHeader("X-User-Id") UUID reportedId,
            @RequestBody ReportToCreate reportToCreate
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{responderId}")
    public void closeAllReportsByResponderId(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestHeader("X-User-Role") UserRole userRole,
            @PathVariable UUID responderId
    ) {
    }
}
