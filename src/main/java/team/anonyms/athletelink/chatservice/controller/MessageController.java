package team.anonyms.athletelink.chatservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import team.anonyms.athletelink.chatservice.dto.controller.message.ActivityRequestMessageControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.ChatMessageControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.PrivateMessageControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.PaginatedActivityRequestMessagesControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.PaginatedChatMessagesControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.PaginatedPrivateMessagesControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.tocreate.ActivityRequestMessageToCreateControllerDto;
import team.anonyms.athletelink.chatservice.dto.controller.message.tocreate.PrivateMessageToCreateControllerDto;

import java.util.UUID;

@RestController
@RequestMapping("/message")
public class MessageController {
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/private/{recipientId}")
    public PaginatedPrivateMessagesControllerDto getPaginatedPrivateMessagesByRecipientId(
            @RequestHeader("X-User-Id") UUID senderId,
            @PathVariable UUID recipientId,
            @RequestParam(required = false) UUID cursor,
            @RequestParam int size
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/private")
    public PrivateMessageControllerDto createPrivateMessage(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody PrivateMessageToCreateControllerDto dto
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/chat/{chatId}")
    public PaginatedChatMessagesControllerDto getPaginatedChatMessagesByChatId(
            @RequestHeader("X-User-Id") UUID userId,
            @PathVariable UUID chatId,
            @RequestParam(required = false) UUID cursor,
            @RequestParam int size
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/chat")
    public ChatMessageControllerDto createChatMessage(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody ChatMessageControllerDto dto
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/activity-request/{activityRequestId}")
    public PaginatedActivityRequestMessagesControllerDto getPaginatedActivityRequestMessagesByActivityRequestId(
            @RequestHeader("X-User-Id") UUID userId,
            @PathVariable UUID activityRequestId,
            @RequestParam(required = false) UUID cursor,
            @RequestParam int size
    ) {
        return null;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/activity-request")
    public ActivityRequestMessageControllerDto createActivityRequestMessage(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody ActivityRequestMessageToCreateControllerDto dto
    ) {
        return null;
    }
}
