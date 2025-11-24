package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.developer.adapters.in.dto.request.CreateGameRequest;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.CreateGameResponse;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.RegisterGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.out.media.FileStoragePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.media.ImageStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final RegisterGameUseCase gameUseCase;
    private final FileStoragePort fileStoragePort;
    private final ImageStoragePort imageStoragePort;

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
                new DeveloperId(UUID.fromString("9f884383-13c1-41c7-8693-0f5c3ef62258"));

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
}
