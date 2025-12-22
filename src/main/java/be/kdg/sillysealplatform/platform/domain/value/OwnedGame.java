package be.kdg.sillysealplatform.platform.domain.value;

import java.util.List;

public record OwnedGame(
        Game game,
        boolean favourite,
        List<AchievementId> achievementsObtained,
        GameHistoryId gameHistoryId
) {
    public OwnedGame markAsFavourite() {
        return new OwnedGame(this.game,true,this.achievementsObtained,this.gameHistoryId);
    }
    public OwnedGame removeFavourite() {
        return new OwnedGame(this.game,false,this.achievementsObtained, this.gameHistoryId);
    }
}
