package be.kdg.sillysealplatform.developer.domain.commands;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

public record CreateGameCommand(
        DeveloperId developerId,
        String key,
        String name,
        String description,
        String shortDescription,
        String rules,
        String version,
        List<String> tags,
        String url,
        String thumbnailUrl,
        String coverImageUrl,
        String backendBundleUrl,
        String frontendBundleUrl
) {
}
