package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.developer.adapters.in.dto.request.CreateGameRequest;
import be.kdg.sillysealplatform.developer.adapters.in.dto.request.EditGameRequest;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.CreateGameResponse;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import be.kdg.sillysealplatform.developer.domain.ports.in.EditGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.RegisterGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.EditGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.media.FileStoragePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.media.ImageStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CreateGameResponse> registerGame(
            @RequestPart("metadata") CreateGameRequest metadata,
            @RequestPart("thumbnail") MultipartFile thumbnail,
            @RequestPart("coverImage") MultipartFile coverImage,
            @RequestPart("backendFiles") MultipartFile backendFiles,
            @RequestPart("frontendFiles") MultipartFile frontendFiles
    ) throws IOException {

        // TODO: later get this from the authenticated user
        DeveloperId developerId =
                new DeveloperId(UUID.fromString("0295272a-d62e-4b7a-89fb-b13735f44238"));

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

        // --- upload backend + frontend bundles ---
        String backendUrl = fileStoragePort.store(
                backendFiles.getInputStream(),
                backendFiles.getOriginalFilename(),
                backendFiles.getContentType(),
                backendFiles.getSize()
        );

        String frontendUrl = fileStoragePort.store(
                frontendFiles.getInputStream(),
                frontendFiles.getOriginalFilename(),
                frontendFiles.getContentType(),
                frontendFiles.getSize()
        );

        CreateGameCommand command = new CreateGameCommand(
                developerId,
                metadata.key(),
                metadata.name(),
                metadata.description(),
                metadata.shortDescription(),
                metadata.rules(),
                metadata.version(),
                metadata.tags(),
                metadata.url(),
                thumbnailUrl,
                coverImageUrl,
                backendUrl,
                frontendUrl
        );

        Game game = gameUseCase.createGame(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateGameResponse(
                        game.getId().id().toString(),
                        game.getKey()
                ));
    }



    @PatchMapping(path = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> editGame(
            @PathVariable("id") String id,
            @RequestPart("metadata") EditGameRequest metadata,
            @RequestPart(required = false) MultipartFile thumbnail,
            @RequestPart(required = false) MultipartFile coverImage,
            @RequestPart(required = false) MultipartFile backendFiles,
            @RequestPart(required = false) MultipartFile frontendFiles
    ) throws IOException {

        // TODO: later get from authenticated user (for now same approach as POST)
        DeveloperId developerId =
                new DeveloperId(UUID.fromString("0295272a-d62e-4b7a-89fb-b13735f44238"));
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

}


