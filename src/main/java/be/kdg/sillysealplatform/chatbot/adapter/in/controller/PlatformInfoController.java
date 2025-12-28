package be.kdg.sillysealplatform.chatbot.adapter.in.controller;

import be.kdg.sillysealplatform.chatbot.adapter.in.request.AddRagContentRequest;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.RagVaultAddResponse;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.RagVaultContentResponse;
import be.kdg.sillysealplatform.chatbot.port.in.usecase.AddPlatformInfoUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.query.GetPlatformInfoQuery;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.AddRagContentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

// TODO: fix this flow
@RestController
@RequestMapping("/api/platform-info")
@RequiredArgsConstructor
public class PlatformInfoController {
    private final GetPlatformInfoQuery getPlatformInfoQuery;
    private final AddPlatformInfoUseCase addPlatformInfoUseCase;

    @GetMapping("/rag-vault")
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<RagVaultContentResponse> getRagVaultContent() {
        var rag = getPlatformInfoQuery.handle();
        return ResponseEntity.ok(new RagVaultContentResponse(rag.getContent(), rag.getTotalChunk()));
    }

    @PostMapping("/rag-vault")
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<RagVaultAddResponse> addRagVaultContent(@RequestBody AddRagContentRequest request) {
        AddRagContentCommand command = new AddRagContentCommand(request.content(), request.autoChunk());
        var rag = addPlatformInfoUseCase.handle(command);
        return ResponseEntity.ok(new RagVaultAddResponse(rag.getTotalChunk(), "Operation successful."));
    }
}
