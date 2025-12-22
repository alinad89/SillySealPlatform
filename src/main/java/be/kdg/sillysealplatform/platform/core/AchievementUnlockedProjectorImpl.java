package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.AchievementUnlockedProjector;
import be.kdg.sillysealplatform.platform.port.in.command.UnlockAchievementCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AchievementUnlockedProjectorImpl implements AchievementUnlockedProjector {
    private final LoadGameLibraryPort loadGameLibraryPort;
    private final SaveGameLibraryPort saveGameLibraryPort;
    private final LoadPlayerPort loadPlayerPort;

    @Override
    public void project(UnlockAchievementCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.subjectId());
        var loadedLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        loadedLibrary.unlockAchievement(command.gameId(), command.achievementKey());
        saveGameLibraryPort.save(loadedLibrary);
    }
}
