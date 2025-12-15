package be.kdg.sillysealplatform.platform.adapter.out.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "game_histories")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GameHistoryJpaEntity {

    @Id
    private UUID id;

    @OneToMany(mappedBy = "history", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<GameSessionJpaEntity> sessions = new HashSet<>();
}
