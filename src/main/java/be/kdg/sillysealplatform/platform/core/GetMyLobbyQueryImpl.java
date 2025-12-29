package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.in.query.GetMyLobbyQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.view.MyLobbyView;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetMyLobbyQueryImpl implements GetMyLobbyQuery {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;

    @Override
    public MyLobbyView getMyLobby(String playerSub) {
        Player player = loadPlayerPort.loadPlayerBySub(playerSub);
        LobbyMembership membership = loadLobbyMembershipPort.loadByPlayerId(player.getId());

        // If player has no lobby, return null
        if (membership.getLobby() == null) {
            return null;
        }

        var game = membership.getLobby().getGame();
        var gameView = new MyLobbyView.GameView(
                game.id().id(),
                game.name(),
                game.thumbnailUrl()
        );

        var otherParticipantsView = membership.getOtherParticipants().stream()
                .map(p -> new MyLobbyView.PlayerView(
                        p.getId().id(),
                        p.getUsername()
                ))
                .collect(Collectors.toList());

        // Collect all player IDs (current player + other participants)
        var playerIds = membership.getOtherParticipants().stream()
                .map(p -> p.getId().id())
                .collect(Collectors.toList());
        playerIds.add(0, player.getId().id());

        // Get game session link (may be null/empty if game hasn't started)
        String gameSessionLink = membership.getLink() != null && !membership.getLink().isEmpty()
                ? membership.getLink()
                : null;

        return new MyLobbyView(
                membership.getLobby().getId().id(),
                membership.getLobby().getKey().value(),
                membership.getLobby().getStatus(),
                membership.getLobby().getAiType(),
                gameView,
                otherParticipantsView,
                membership.isOwner(),
                gameSessionLink,
                playerIds
        );
    }
}
