package be.kdg.sillysealplatform.developer.adapters.in.game;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapters.in.dto.request.CreateAchievementRequest;
import be.kdg.sillysealplatform.developer.adapters.in.dto.request.UpdateAchievementRequest;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.AchievementListItemResponse;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.AchievementResponse;
import be.kdg.sillysealplatform.developer.domain.AchievementId;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.ports.in.CreateAchievementUseCase;
import be.kdg.sillysealplatform.developer.ports.in.RemoveAchievementUseCase;
import be.kdg.sillysealplatform.developer.ports.in.UpdateAchievementUseCase;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateAchievementCommand;
import be.kdg.sillysealplatform.developer.ports.in.command.RemoveAchievementCommand;
import be.kdg.sillysealplatform.developer.ports.in.command.UpdateAchievementCommand;
import be.kdg.sillysealplatform.developer.ports.in.query.ListGameAchievementsQuery;
import be.kdg.sillysealplatform.developer.ports.out.media.ImageStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class AchievementController {
    private final CreateAchievementUseCase createAchievementUseCase;
    private final RemoveAchievementUseCase removeAchievementUseCase;
    private final UpdateAchievementUseCase updateAchievementUseCase;
    private final ListGameAchievementsQuery listGameAchievementsQuery;
    private final ImageStoragePort imageStoragePort;

    @PostMapping(
            path = "/{id}/achievements",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<AchievementResponse> createAchievement(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id,
            @RequestPart("metadata") CreateAchievementRequest metadata,
            @RequestPart("icon") MultipartFile icon
    ) throws IOException {

        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));

        GameId gameId = new GameId(UUID.fromString(id));

        String iconUrl = imageStoragePort.store(
                icon.getInputStream(),
                icon.getOriginalFilename(),
                icon.getContentType(),
                icon.getSize()
        );

        var command = new CreateAchievementCommand(
                gameId,
                developerId,
                metadata.name(),
                metadata.instructions(),
                iconUrl
        );

        var achievement = createAchievementUseCase.createAchievement(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AchievementResponse(
                        achievement.getId().id().toString(),
                        achievement.getName(),
                        achievement.getInstructions(),
                        achievement.getIconUrl()
                ));
    }
    @PatchMapping(
            path = "/{id}/achievements/{achId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Void> updateAchievement(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id,
            @PathVariable("achId") String achId,
            @RequestPart("metadata") UpdateAchievementRequest metadata,
            @RequestPart(value = "icon", required = false) MultipartFile icon
    ) throws IOException {

        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));

        GameId gameId = new GameId(UUID.fromString(id));
        AchievementId achievementId = new AchievementId(UUID.fromString(achId));

        String iconUrl = null;

        if (icon != null && !icon.isEmpty()) {
            iconUrl = imageStoragePort.store(
                    icon.getInputStream(),
                    icon.getOriginalFilename(),
                    icon.getContentType(),
                    icon.getSize()
            );
        }

        var command = new UpdateAchievementCommand(
                gameId,
                achievementId,
                developerId,
                metadata.name(),
                metadata.instructions(),
                iconUrl
        );

        updateAchievementUseCase.update(command);

        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}/achievements")
    public ResponseEntity<List<AchievementListItemResponse>> listAchievements(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id
    ) {
        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));

        GameId gameId = new GameId(UUID.fromString(id));

        var achievements = listGameAchievementsQuery.list(gameId, developerId);

        var response = achievements.stream()
                .map(a -> new AchievementListItemResponse(
                        a.getId().id().toString(),
                        a.getName(),
                        a.getInstructions(),
                        a.getIconUrl()
                ))
                .toList();

        return response.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/achievements/{achievementId}")
    public ResponseEntity<Void> removeAchievement(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id,
            @PathVariable("achievementId") String achievementId
    ) {
        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));

        RemoveAchievementCommand command = new RemoveAchievementCommand(
                new GameId(UUID.fromString(id)),
                new AchievementId(UUID.fromString(achievementId)),
                developerId
        );

        removeAchievementUseCase.remove(command);

        return ResponseEntity.noContent().build();
    }
}
