package be.kdg.sillysealplatform.developer.adapters.out.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "administrators")
@Getter
@Setter
@NoArgsConstructor
public class AdministratorJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String email;

    private String sub;



    public AdministratorJpaEntity(UUID id, String email, String sub) {
        this.id = id;
        this.email = email;
        this.sub = sub;
    }
}
