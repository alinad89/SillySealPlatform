package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "developers", schema = "developer")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DeveloperJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String externalReference;

    @Column(name = "api_key", nullable = false)
    private UUID apiKey;

}
