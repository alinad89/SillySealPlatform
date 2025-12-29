package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.projector.AchievementUnlockedProjector;
import be.kdg.sillysealplatform.platform.port.in.dto.command.UnlockAchievementCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AchievementUnlockedProjectorImpl implements AchievementUnlockedProjector {
    private final LoadGameLibraryPort loadGameLibraryPort;
    private final List<SaveGameLibraryPort> saveGameLibraryPorts;
    private final LoadPlayerPort loadPlayerPort;

    @Override
    public void project(UnlockAchievementCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.subjectId());
        var loadedLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        loadedLibrary.unlockAchievement(command.gameId(), command.achievementKey());
        for (SaveGameLibraryPort saveGameLibraryPort : saveGameLibraryPorts){
            saveGameLibraryPort.save(loadedLibrary);
        }
    }
}
