package be.kdg.sillysealplatform.chatbot.adapter.out.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(schema = "chatbot")
@NoArgsConstructor
@Getter
public class UserJpaEntity {
    @Id
    private UUID userId;
    private String username;
    private String externalReference;

    public UserJpaEntity(UUID userId, String username, String externalReference) {
        this.userId = userId;
        this.username = username;
        this.externalReference = externalReference;
    }
}
