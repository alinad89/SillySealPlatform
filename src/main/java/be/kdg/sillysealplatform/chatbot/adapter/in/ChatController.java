package be.kdg.sillysealplatform.chatbot.adapter.in;

import be.kdg.sillysealplatform.chatbot.adapter.in.request.CreateChatRequest;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.ChatIdResponse;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.in.CreateChatUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.CreateChatCommand;
import be.kdg.sillysealplatform.chatbot.port.out.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/chats")
@RequiredArgsConstructor
public class ChatController {

    private final CreateChatUseCase createChatUseCase;

    @PostMapping
    public ResponseEntity<ChatIdResponse> createChat(@RequestBody CreateChatRequest request) {
        Chat chat = createChatUseCase.handle(new CreateChatCommand(new UserId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")),
                request.messageContent()));

        return ResponseEntity.status(HttpStatus.CREATED).body(new ChatIdResponse(chat.getChatId().id().toString()));
    }
}
