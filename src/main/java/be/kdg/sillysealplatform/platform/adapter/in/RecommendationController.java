package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.platform.adapter.out.dto.RecommendationResponse;
import be.kdg.sillysealplatform.platform.port.in.query.GetPlayerRecommendationsQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlayerRecommendationsQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RecommendationController {

    private final GetPlayerRecommendationsQuery getPlayerRecommendationsQuery;

    @GetMapping("/recommendations/{playerId}")
    public ResponseEntity<RecommendationResponse> getRecommendations(@PathVariable String playerId) {
        var response = getPlayerRecommendationsQuery.handle(
                new FindPlayerRecommendationsQuery(UUID.fromString(playerId))
        );
        return ResponseEntity.ok(response);
    }
}
