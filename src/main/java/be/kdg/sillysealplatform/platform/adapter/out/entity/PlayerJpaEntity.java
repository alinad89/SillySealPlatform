package be.kdg.sillysealplatform.platform.adapter.out.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "players", schema = "platform")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private String sub;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private UUID gameLibrary;

    @Column(nullable = false)
    private UUID history;
}
