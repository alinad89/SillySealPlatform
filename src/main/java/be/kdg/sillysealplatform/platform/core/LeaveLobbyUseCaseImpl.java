package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.usecase.LeaveLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LeaveLobbyUseCaseImpl implements LeaveLobbyUseCase {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @Override
    public void leaveLobby(String subjectId) {
        Player player = loadPlayerPort.loadPlayerBySub(subjectId);
        var membership = loadLobbyMembershipPort.loadByPlayerId(player.getId());

        membership.finishSession();

        for (SaveLobbyMembershipPort port : saveLobbyMembershipPorts) {
            membership = port.save(membership);
        }
    }
}
