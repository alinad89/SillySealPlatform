package be.kdg.sillysealplatform.platform.adapter.in.listener;

import be.kdg.sillysealplatform.common.events.platform.AchievementUnlockedEvent;
import be.kdg.sillysealplatform.platform.port.in.dto.command.UnlockAchievementCommand;
import be.kdg.sillysealplatform.platform.port.in.projector.AchievementUnlockedProjector;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@SpringBootTest
@ActiveProfiles("test")
class AchievementUnlockedListenerIntegrationTest {

    @Autowired
    private AchievementUnlockedListener listener;

    @MockitoBean
    private AchievementUnlockedProjector projector;

    @Test
    void shouldProjectUnlockCommandWhenEventReceived() {
        var gameId = UUID.randomUUID();
        var event = new AchievementUnlockedEvent("player-123", "ACH-1", gameId.toString());

        listener.on(event);

        ArgumentCaptor<UnlockAchievementCommand> captor = ArgumentCaptor.forClass(UnlockAchievementCommand.class);
        verify(projector).project(captor.capture());

        UnlockAchievementCommand command = captor.getValue();
        assertEquals(event.subjectId(), command.subjectId());
        assertEquals(event.achievementName(), command.achievementKey());
        assertEquals(gameId, command.gameId().id());
    }

    @Test
    void shouldFailWhenGameKeyIsNotUuid() {
        var event = new AchievementUnlockedEvent("player-123", "ACH-1", "not-a-uuid");

        assertThrows(IllegalArgumentException.class, () -> listener.on(event));
        verifyNoInteractions(projector);
    }
}
