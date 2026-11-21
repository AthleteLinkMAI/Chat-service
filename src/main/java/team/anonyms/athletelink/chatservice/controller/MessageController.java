package team.anonyms.athletelink.chatservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import team.anonyms.athletelink.chatservice.dto.controller.message.*;
import team.anonyms.athletelink.chatservice.dto.controller.message.paginated.*;
import team.anonyms.athletelink.chatservice.dto.controller.message.tocreate.*;
import team.anonyms.athletelink.chatservice.mapper.MessageMapper;
import team.anonyms.athletelink.chatservice.service.MessageService;

import java.util.UUID;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;
    private final MessageMapper mapper;

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/private/{recipientId}")
    public PaginatedPrivateMessagesControllerDto getPaginatedPrivateMessagesByRecipientId(
            @RequestHeader("X-User-Id") UUID senderId,
            @PathVariable UUID recipientId,
            @RequestParam(required = false) UUID cursor,
            @RequestParam int size
    ) {
        return mapper.toPrivatePage(messageService.getPrivate(senderId, recipientId, cursor, size));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/private")
    public PrivateMessageControllerDto createPrivateMessage(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody PrivateMessageToCreateControllerDto dto
    ) {
        return mapper.toPrivate(messageService.createPrivate(userId, dto.recipientId(), dto.message()));
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/chat/{chatId}")
    public PaginatedChatMessagesControllerDto getPaginatedChatMessagesByChatId(
            @RequestHeader("X-User-Id") UUID userId,
            @PathVariable UUID chatId,
            @RequestParam(required = false) UUID cursor,
            @RequestParam int size
    ) {
        return mapper.toChatPage(messageService.getChat(userId, chatId, cursor, size));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/chat")
    public ChatMessageControllerDto createChatMessage(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody ChatMessageControllerDto dto
    ) {
        // В каркасе ChatMessageControllerDto, хотя есть ChatMessageToCreateControllerDto.
        // Используем корректный DTO для создания:
        return mapper.toChat(messageService.createChat(userId, dto.chatId(), dto.message()));
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/activity-request/{activityRequestId}")
    public PaginatedActivityRequestMessagesControllerDto getPaginatedActivityRequestMessagesByActivityRequestId(
            @RequestHeader("X-User-Id") UUID userId,
            @PathVariable UUID activityRequestId,
            @RequestParam(required = false) UUID cursor,
            @RequestParam int size
    ) {
        return mapper.toActivityRequestPage(
                messageService.getActivityRequest(userId, activityRequestId, cursor, size));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/activity-request")
    public ActivityRequestMessageControllerDto createActivityRequestMessage(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody ActivityRequestMessageToCreateControllerDto dto
    ) {
        return mapper.toActivityRequest(
                messageService.createActivityRequest(userId, dto.activityRequestId(), dto.message()));
    }
}