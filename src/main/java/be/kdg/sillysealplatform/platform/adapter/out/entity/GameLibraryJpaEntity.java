package be.kdg.sillysealplatform.platform.adapter.out.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "game_libraries")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GameLibraryJpaEntity {

    @Id
    private UUID id;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "library_id", nullable = false)
    private List<OwnedGameJpaEntity> games = new ArrayList<>();
}
