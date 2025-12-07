package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.in.GetMyLobbyQuery;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetMyLobbyQueryImpl implements GetMyLobbyQuery {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;

    @Override
    public Optional<LobbyMembership> getMyLobby(String subjectId) {
        try {
            Player player = loadPlayerPort.loadPlayerBySub(subjectId);
            LobbyMembership membership = loadLobbyMembershipPort.loadByPlayerId(player.getId());

            if (membership.getLobby() == null) {
                return Optional.empty();
            }

            return Optional.of(membership);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
