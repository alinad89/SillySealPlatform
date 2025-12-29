package be.kdg.sillysealplatform.platform.port.in.dto.querydto;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;

import java.util.List;

public record FindPlatformGamesWithOwnershipQuery(
        String sub,
        String searchQuery,
        List<GameTags> tags
) {
}
