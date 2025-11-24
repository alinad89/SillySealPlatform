package be.kdg.sillysealplatform.developer.adapters.out.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "developers")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DeveloperJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "developer_id")
    private List<GameJpaEntity> games = new ArrayList<>();

    public DeveloperJpaEntity(UUID id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.games = new ArrayList<>();
    }

}
