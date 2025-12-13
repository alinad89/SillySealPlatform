package be.kdg.sillysealplatform.platform.domain.value;

import java.util.List;

public record OwnedGame(
        Game game,
        boolean favourite,
        List<AchievementId> achievementsObtained
) {
    public OwnedGame markAsFavourite() {
        return new OwnedGame(this.game,true,this.achievementsObtained);
    }
    public OwnedGame removeFavourite() {
        return new OwnedGame(this.game,false,this.achievementsObtained);
    }
}
