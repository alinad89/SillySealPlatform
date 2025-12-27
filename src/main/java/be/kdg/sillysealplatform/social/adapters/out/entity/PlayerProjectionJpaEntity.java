package be.kdg.sillysealplatform.social.adapters.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "player_projections", schema = "social")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerProjectionJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false, unique = true)
    private String externalReference;

    @Column(nullable = false, unique = true)
    private String email;
}
