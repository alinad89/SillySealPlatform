package be.kdg.sillysealplatform.chatbot.adapter.in.controller;

import be.kdg.sillysealplatform.chatbot.adapter.in.request.EditPlatformRequest;
import be.kdg.sillysealplatform.chatbot.adapter.in.response.PlatformResponse;
import be.kdg.sillysealplatform.chatbot.port.in.EditPlatformInfoUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.GetPlatformQuery;
import be.kdg.sillysealplatform.chatbot.port.in.command.EditPlatformInfoCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/platform-info")
@RequiredArgsConstructor
public class PlatformInfoController {
    private final EditPlatformInfoUseCase editPlatformInfoUseCase;
    private final GetPlatformQuery getPlatformQuery;

    @PatchMapping
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<Void> editPlatformInfo(
            @RequestBody EditPlatformRequest request) {
        editPlatformInfoUseCase.handle(new EditPlatformInfoCommand(request.gameplayInfo(), request.navigationInfo(),
                request.accountManagement()));
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<PlatformResponse> getPlatformInfo() {
        var queryResult = getPlatformQuery.handle();
        return ResponseEntity.ok(new PlatformResponse(queryResult.getGameplayInfo(),
                queryResult.getNavigationInfo(),queryResult.getAccountManagementInfo()));
    }
}
