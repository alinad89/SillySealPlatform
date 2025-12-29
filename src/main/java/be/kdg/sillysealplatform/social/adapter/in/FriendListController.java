package be.kdg.sillysealplatform.social.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.social.adapter.in.dto.response.FriendResponse;
import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.port.in.query.ListFriendsQuery;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/friend-lists")
@RequiredArgsConstructor
public class FriendListController {

    private final ListFriendsQuery listFriendsQuery;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @GetMapping("/me")
    public ResponseEntity<List<FriendResponse>> getFriendList(
            @AuthenticationPrincipal CustomPrincipal principal
    ) {
        // Convert Keycloak subject ID to platform player ID
        var externalRef = be.kdg.sillysealplatform.social.domain.ExternalPlayerReference.of(principal.subjectId());
        var playerProjection = loadPlayerProjectionPort.findByExternalReference(externalRef)
                .orElseThrow(() -> new IllegalArgumentException("Player not found for subject ID: " + principal.subjectId()));

        UUID playerId = playerProjection.id().value();

        var friends = listFriendsQuery.listFriendsForPlayer(playerId).stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(friends);
    }

    private FriendResponse toResponse(PlayerProjection player) {
        return new FriendResponse(
                player.id().value(),
                player.email(),
                player.username()
        );
    }
}
