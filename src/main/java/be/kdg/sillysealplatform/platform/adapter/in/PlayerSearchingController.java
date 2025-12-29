package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlayerSearchResponse;
import be.kdg.sillysealplatform.platform.port.in.query.SearchPlayersQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.SearchPlayerByUsernameQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerSearchingController {

    private final SearchPlayersQuery searchPlayersQuery;

    @GetMapping
    public ResponseEntity<List<PlayerSearchResponse>> searchPlayers(
            @AuthenticationPrincipal CustomPrincipal currentUser,
            @RequestParam(required = false) String username) {
        var foundPlayersResponseList = searchPlayersQuery.handle(new SearchPlayerByUsernameQuery(currentUser.subjectId(), username))
                .stream()
                .map(player -> new PlayerSearchResponse(
                        player.getId().id().toString(),
                        player.getUsername()
                ))
                .toList();
        if (foundPlayersResponseList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(foundPlayersResponseList);
    }
}
