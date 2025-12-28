package be.kdg.sillysealplatform.social.adapter.in;

import be.kdg.sillysealplatform.social.adapter.in.dto.response.FriendResponse;
import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.port.in.query.ListAllPlayersQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/social/players")
@RequiredArgsConstructor
public class PlayerController {
    private final ListAllPlayersQuery listAllPlayersQuery;
    @GetMapping
    public ResponseEntity<List<FriendResponse>> getAllPlayers() {
        var players = listAllPlayersQuery.listAllPlayers().stream()
                .map(this::toResponse)
                .toList();

        if (players.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(players);
    }

    private FriendResponse toResponse(PlayerProjection player) {
        return new FriendResponse(
                player.id().value(),
                player.email(),
                player.username()
        );
    }
}
