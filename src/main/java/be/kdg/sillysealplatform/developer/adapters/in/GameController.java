package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapters.in.dto.request.*;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.*;
import be.kdg.sillysealplatform.developer.domain.*;
import be.kdg.sillysealplatform.developer.domain.exception.UnsupportedGameStatusChangeException;
import be.kdg.sillysealplatform.developer.ports.in.*;
import be.kdg.sillysealplatform.developer.ports.in.command.*;
import be.kdg.sillysealplatform.developer.ports.in.query.GameQueryPort;
import be.kdg.sillysealplatform.developer.ports.in.query.ListDeveloperGamesQuery;
import be.kdg.sillysealplatform.developer.ports.in.query.ListGameAchievementsQuery;
import be.kdg.sillysealplatform.developer.ports.out.media.FileStoragePort;
import be.kdg.sillysealplatform.developer.ports.out.media.ImageStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final RegisterGameUseCase gameUseCase;
    private final FileStoragePort fileStoragePort;
    private final ImageStoragePort imageStoragePort;
    private final EditGameUseCase editGameUseCase;
    private final MarkGameOnlineUseCase markGameOnlineUseCase;
    private final MarkGameReadyForPublishingUseCase markGameReadyForPublishingUseCase;
    private final TriggerSelfPlayUseCase triggerSelfPlayUseCase;
    private final GameQueryPort gameQueryPort;
    private final RemoveGameUseCase removeGameUseCase;
    private final ListDeveloperGamesQuery listDeveloperGamesQuery;
    private final CreateAchievementUseCase createAchievementUseCase;
    private final RemoveAchievementUseCase removeAchievementUseCase;
    private final UpdateAchievementUseCase updateAchievementUseCase;
    private final ListGameAchievementsQuery listGameAchievementsQuery;
    private final RejectGameUseCase rejectGameUseCase;



    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CreateGameResponse> registerGame(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @RequestPart("metadata") CreateGameRequest metadata,
            @RequestPart("thumbnail") MultipartFile thumbnail,
            @RequestPart("coverImage") MultipartFile coverImage,
            @RequestPart(value = "backendFiles", required = false) MultipartFile backendFiles
    ) throws IOException {

        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));

        // --- upload images ---
        String thumbnailUrl = imageStoragePort.store(
                thumbnail.getInputStream(),
                thumbnail.getOriginalFilename(),
                thumbnail.getContentType(),
                thumbnail.getSize()
        );

        String coverImageUrl = imageStoragePort.store(
                coverImage.getInputStream(),
                coverImage.getOriginalFilename(),
                coverImage.getContentType(),
                coverImage.getSize()
        );

        String backendUrl = null;
        String url = metadata.url();

        boolean hasUrl = url != null && !url.isBlank();
        boolean hasBackend = backendFiles != null && !backendFiles.isEmpty();

        if (hasUrl && hasBackend) {
            throw new IllegalArgumentException("Provide either 'url' OR 'backendFiles', not both.");
        }
        if (!hasUrl && !hasBackend) {
            throw new IllegalArgumentException("You must provide either 'url' or 'backendFiles'.");
        }

        if (hasBackend) {
            backendUrl = fileStoragePort.store(
                    backendFiles.getInputStream(),
                    backendFiles.getOriginalFilename(),
                    backendFiles.getContentType(),
                    backendFiles.getSize()
            );
            url = null;
        }

        CreateGameCommand command = new CreateGameCommand(
                developerId,
                metadata.name(),
                metadata.description(),
                metadata.shortDescription(),
                metadata.rules(),
                metadata.version(),
                metadata.tags(),
                url,
                thumbnailUrl,
                coverImageUrl,
                backendUrl,
                new GamePrice(metadata.priceUnits())
        );

        Game game = gameUseCase.createGame(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateGameResponse(
                        game.getId().id().toString()
                ));
    }




    @PatchMapping(path = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> editGame(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id,
            @RequestPart("metadata") EditGameRequest metadata,
            @RequestPart(required = false) MultipartFile thumbnail,
            @RequestPart(required = false) MultipartFile coverImage,
            @RequestPart(required = false) MultipartFile backendFiles,
            @RequestPart(required = false) MultipartFile frontendFiles
    ) throws IOException {

        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));
        GameId gameId = new GameId(UUID.fromString(id));

        // Only generate URLs when new files are uploaded.
        String thumbnailUrl = null;
        if (thumbnail != null && !thumbnail.isEmpty()) {
            thumbnailUrl = imageStoragePort.store(
                    thumbnail.getInputStream(),
                    thumbnail.getOriginalFilename(),
                    thumbnail.getContentType(),
                    thumbnail.getSize()
            );
        }

        String coverImageUrl = null;
        if (coverImage != null && !coverImage.isEmpty()) {
            coverImageUrl = imageStoragePort.store(
                    coverImage.getInputStream(),
                    coverImage.getOriginalFilename(),
                    coverImage.getContentType(),
                    coverImage.getSize()
            );
        }

        String backendUrl = null;
        if (backendFiles != null && !backendFiles.isEmpty()) {
            backendUrl = fileStoragePort.store(
                    backendFiles.getInputStream(),
                    backendFiles.getOriginalFilename(),
                    backendFiles.getContentType(),
                    backendFiles.getSize()
            );
        }

        String frontendUrl = null;
        if (frontendFiles != null && !frontendFiles.isEmpty()) {
            frontendUrl = fileStoragePort.store(
                    frontendFiles.getInputStream(),
                    frontendFiles.getOriginalFilename(),
                    frontendFiles.getContentType(),
                    frontendFiles.getSize()
            );
        }

        EditGameCommand command = new EditGameCommand(
                gameId,
                developerId,
                metadata.description(),
                metadata.rules(),
                metadata.shortDescription(),
                metadata.tags(),
                metadata.version(),
                thumbnailUrl,
                coverImageUrl,
                backendUrl,
                frontendUrl
        );

        editGameUseCase.editGame(command);

        return ResponseEntity.noContent().build(); // 204
    }

    @PatchMapping( "/{id}/status")
    public ResponseEntity<Void> changeStatus(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id,
            @RequestBody ChangeGameStatusRequest request
    ) {
        GameId gameId = new GameId(UUID.fromString(id));
        UUID userUuid = UUID.fromString(customPrincipal.subjectId());

        boolean isAdmin = hasRole(customPrincipal, "admin");
        boolean isDeveloper = hasRole(customPrincipal, "developer");

        if (request.action() == ChangeGameStatusAction.MARK_ONLINE) {
            if (!isAdmin) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            AdministratorId adminId =
                    new AdministratorId(userUuid);
            MarkGameOnlineCommand command = new MarkGameOnlineCommand(gameId, adminId);
            markGameOnlineUseCase.markGameOnline(command);
            return ResponseEntity.noContent().build();
        }

        if (request.action() == ChangeGameStatusAction.MARK_READY_FOR_PUBLISHING) {
            if (!isDeveloper) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            DeveloperId developerId =
                    new DeveloperId(userUuid);
            MarkGameReadyForPublishingCommand command =
                    new MarkGameReadyForPublishingCommand(gameId, developerId);
            markGameReadyForPublishingUseCase.markGameReadyForPublishing(command);
            return ResponseEntity.noContent().build();
        }

        if (request.action() == ChangeGameStatusAction.MARK_REJECTED) {
            if (!isAdmin) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            // Admin rejecting the game
            AdministratorId adminId =
                    new AdministratorId(userUuid);
            RejectGameCommand command = new RejectGameCommand(gameId, adminId);
            rejectGameUseCase.reject(command);
            return ResponseEntity.noContent().build();
        }

        throw new UnsupportedGameStatusChangeException(request.action());
    }



//    @GetMapping
//    public ResponseEntity<List<GameListItemResponse>> getGames(
//            @AuthenticationPrincipal CustomPrincipal customPrincipal,
//            @RequestParam(value = "search", required = false) String search
//    ) {
//        //TODO: make someone redo this one in order to return only relevant games based on user
////        var games = (search == null || search.isBlank())
////                ? gameQueryPort.listGames()
////                : gameQueryPort.searchGames(search);
////
////        var response = games.stream()
////                .map(GameListItemResponse::fromDomain)
////                .toList();
////
////        if (response.isEmpty()) {
////            return ResponseEntity.noContent().build();
////        }
////
////        return ResponseEntity.ok(response);
//    }


    @GetMapping( "/{id}")
    public ResponseEntity<GameDetailsResponse> getGameDetails(
            @PathVariable("id") String id
    ) {
        // TODO: This also should be checking ownership
        GameId gameId = new GameId(UUID.fromString(id));
        var game = gameQueryPort.getGameDetails(gameId);

        return ResponseEntity.ok(GameDetailsResponse.fromDomain(game));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeGame(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id
    ) {
        GameId gameId = new GameId(UUID.fromString(id));

        DeveloperId developerId =
                new DeveloperId(UUID.fromString(customPrincipal.subjectId()));

        removeGameUseCase.removeGame(
                new RemoveGameCommand(gameId, developerId)
        );
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<DeveloperGameListItemResponse>> listMyGames(
            @AuthenticationPrincipal CustomPrincipal customPrincipal
    ) {
        List<Game> games;
        if (customPrincipal.roles().contains("admin")) {
            games = gameQueryPort.listGames();
        } else {
            DeveloperId developerId =
                    new DeveloperId(UUID.fromString(customPrincipal.subjectId()));
            games = listDeveloperGamesQuery.listGamesForDeveloper(developerId);
        }
        var body = games.stream()
                .map(DeveloperGameListItemResponse::fromDomain)
                .toList();

        if (body.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(body);
    }



    @PostMapping(path = "/{id}/selfplay", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> triggerSelfPlay(
            @AuthenticationPrincipal CustomPrincipal customPrincipal,
            @PathVariable("id") String id,
            @RequestBody TriggerSelfPlayRequest request
    ) {
        GameId gameId = new GameId(UUID.fromString(id));
        AdministratorId adminId =
                new AdministratorId(UUID.fromString(customPrincipal.subjectId()));

        var command = new be.kdg.sillysealplatform.developer.ports.in.command.TriggerSelfPlayCommand(
                gameId,
                adminId,
                request.episodes(),
                SelfPlayDifficulty.valueOf(
                        request.playerOneDifficulty().name()
                ),
                SelfPlayDifficulty.valueOf(
                        request.playerTwoDifficulty().name()
                ),
                request.mctsConfig().toDomain()
        );

        triggerSelfPlayUseCase.trigger(command);

        return ResponseEntity.accepted().build();
    }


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

    private boolean hasRole(CustomPrincipal principal, String role) {
        return principal.roles() != null && principal.roles().contains(role);
    }
}

