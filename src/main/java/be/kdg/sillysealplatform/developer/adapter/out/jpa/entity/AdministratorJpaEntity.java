package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "administrators", schema = "developer")
@Getter
@Setter
@NoArgsConstructor
public class AdministratorJpaEntity {

    @Id
    private UUID id;

    private String email;

    private String sub;



    public AdministratorJpaEntity(UUID id, String email, String sub) {
        this.id = id;
        this.email = email;
        this.sub = sub;
    }
}
