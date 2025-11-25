package be.kdg.sillysealplatform.chatbot.adapter.in;

import be.kdg.sillysealplatform.chatbot.adapter.in.request.CreateChatRequest;
import be.kdg.sillysealplatform.chatbot.adapter.in.request.PostChatMessageRequest;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.ChatContentResponse;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.ChatIdResponse;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.GeneralChatResponse;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.MessageResponse;
import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.port.in.CreateChatUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.GetChatQuery;
import be.kdg.sillysealplatform.chatbot.port.in.GetChatsQuery;
import be.kdg.sillysealplatform.chatbot.port.in.PostMessageUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.CreateChatCommand;
import be.kdg.sillysealplatform.chatbot.port.in.command.PostMessageCommand;
import be.kdg.sillysealplatform.chatbot.port.in.queries.GetChatContentQuery;
import be.kdg.sillysealplatform.chatbot.port.in.queries.GetChatsOfUserQuery;
import be.kdg.sillysealplatform.chatbot.port.out.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chats")
@RequiredArgsConstructor
public class ChatController {

    private final CreateChatUseCase createChatUseCase;
    private final PostMessageUseCase postMessageUseCase;
    private final GetChatsQuery getChatsQuery;
    private final GetChatQuery getChatQuery;

    @PostMapping
    public ResponseEntity<ChatIdResponse> createChat(@RequestBody CreateChatRequest request) {
        Chat chat = createChatUseCase.handle(new CreateChatCommand(new UserId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")),
                request.message()));

        return ResponseEntity.status(HttpStatus.CREATED).body(new ChatIdResponse(chat.getChatId().id().toString()));
    }

    @PostMapping("{id}")
    public ResponseEntity<ChatIdResponse> postMessage(@PathVariable UUID id,
            @RequestBody PostChatMessageRequest request) {
        Chat chat = postMessageUseCase.handle(new PostMessageCommand(new UserId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")),
                request.message(), new ChatId(id)));
        return ResponseEntity.status(HttpStatus.CREATED).body(new ChatIdResponse(chat.getChatId().id().toString()));
    }

    @GetMapping
    public ResponseEntity<List<GeneralChatResponse>> getAllChats() {
        var chats = getChatsQuery.getAllChats(new GetChatsOfUserQuery(
                new UserId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")
        )));
        if (chats.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(chats.stream().map(c -> new GeneralChatResponse(c.getChatId().id().toString(),c.getChatName())).toList());
    }

    @GetMapping("{id}")
    public ResponseEntity<ChatContentResponse> getChatContent(@PathVariable UUID id) {
        Chat chat = getChatQuery.handle(new GetChatContentQuery(
                new UserId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")),
                new ChatId(id)
        ));
        return ResponseEntity.status(HttpStatus.OK).body(new ChatContentResponse(
                chat.getChatName(),
                chat.getMessages().stream().map(m -> new MessageResponse(
                        m.content(), m.aiMessage()
                )).toList()
        ));
    }
}
