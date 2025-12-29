package be.kdg.sillysealplatform.chessanticorruption.adapter.out.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "chess_acl_lobby_projections", schema = "chessanticorruption")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LobbyProjectionJpaEntity {

    @Id
    @Column(name = "lobby_id")
    private UUID lobbyId;

    @ElementCollection
    @CollectionTable(
            schema = "chessanticorruption",
            name = "chess_acl_lobby_projection_players",
            joinColumns = @JoinColumn(name = "lobby_id")
    )
    @Column(name = "player_id")
    private List<UUID> playerIds = new ArrayList<>();

    @Column(name = "external_game_session_id")
    private String externalGameSessionId;
}
