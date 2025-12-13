package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.adapter.in.response.dto.AchievementFromLibraryDto;
import be.kdg.sillysealplatform.platform.adapter.in.response.dto.GameFromLibraryDto;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.OwnedGame;

import java.util.List;

public record GameLibraryResponse(
    GameFromLibraryDto game,
    boolean favourite
) {
    public static GameLibraryResponse from(OwnedGame ownedGame) {
        var game = new GameFromLibraryDto(
                ownedGame.game().id().id().toString(),
                ownedGame.game().name(),
                ownedGame.game().description(),
                ownedGame.game().thumbnailUrl(),
                ownedGame.game().coverImageUrl(),
                ownedGame.game().rules(),
                ownedGame.game().shortDescription(),
                ownedGame.game().tags().stream()
                        .map(GameTags::toString)
                        .toList(),
                ownedGame.game().version(),
                ownedGame.game().achievements().stream().map(
                        a -> new AchievementFromLibraryDto(
                                a.id().id().toString(),
                                a.name(),
                                a.iconUrl(),
                                a.instructions(),
                                ownedGame.achievementsObtained().contains(a.id())
                                )
                ).toList()
        );
        return new GameLibraryResponse(
                game,
                ownedGame.favourite()
        );
    }
}
